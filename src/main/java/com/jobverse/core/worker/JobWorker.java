package com.jobverse.core.worker;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobverse.core.entity.Job;
import com.jobverse.core.executors.JobExecutor;
import com.jobverse.shared.enums.JobType;
import com.jobverse.shared.enums.QueueType;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Component
public class JobWorker {
    private static final Logger LOGGER = LoggerFactory.getLogger(JobWorker.class);

    private static final int WORKER_THREAD_COUNT = 5;
    private static final int POLLING_INTERVAL_MS = 100;

    private final ObjectMapper objectMapper;
    private final RedisTemplate<String, String> redisTemplate;
    private final Map<JobType, JobExecutor> jobExecutorMap = new EnumMap<>(JobType.class);
    private final Map<JobType, Class<?>> jobPayloadTypeMap = new EnumMap<>(JobType.class);
    private final ExecutorService workerPool = Executors.newFixedThreadPool(WORKER_THREAD_COUNT);
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = new Thread(r, "JOB_DISPATCHER_THREAD");
        t.setDaemon(true);
        return t;
    });

    public JobWorker(ObjectMapper objectMapper, RedisTemplate<String, String> redisTemplate, List<JobExecutor> jobExecutors) {
        this.objectMapper = objectMapper;
        this.redisTemplate = redisTemplate;
        for (JobExecutor executor : jobExecutors) {
            jobExecutorMap.put(executor.getJobType(), executor);
            jobPayloadTypeMap.put(executor.getJobType(), executor.getPayLoadType());
        }
    }

    @PostConstruct
    public void startDispatcher() {
        scheduler.scheduleWithFixedDelay(this::pollAndDispatchJob, 0, POLLING_INTERVAL_MS, TimeUnit.MILLISECONDS);
        LOGGER.info("Job dispatcher started with {} worker threads", WORKER_THREAD_COUNT);
    }

    private void pollAndDispatchJob() {
        try {
            String jobJson = redisTemplate.opsForList().rightPop(QueueType.PRIORITY.name());
            if (jobJson == null) {
                jobJson = redisTemplate.opsForList().rightPop(QueueType.NORMAL.name());
            }

            if (jobJson != null) {
                final String finalJobJson = jobJson;
                workerPool.submit(() -> processJob(finalJobJson));
            }
        } catch (Exception e) {
            LOGGER.error("Error while polling and dispatching job", e);
        }
    }

    private void processJob(String jobJson) {
        try {
            Job job = objectMapper.readValue(jobJson, Job.class);
            JobExecutor executor = jobExecutorMap.get(job.getJobType());

            if (executor == null) {
                LOGGER.warn("No executor found for job type: {}", job.getJobType());
                return;
            }

            executor.execute(job);
            LOGGER.debug("Executed job of type: {}", job.getJobType());

        } catch (JsonProcessingException e) {
            LOGGER.error("Failed to deserialize job JSON: {}", jobJson, e);
        } catch (Exception e) {
            LOGGER.error("Error executing job: {}", jobJson, e);
        }
    }
}
