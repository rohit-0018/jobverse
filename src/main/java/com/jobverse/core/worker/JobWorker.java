package com.jobverse.core.worker;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobverse.core.entity.Job;
import com.jobverse.core.executors.JobExecutor;
import com.jobverse.shared.enums.JobType;
import com.jobverse.shared.enums.QueueType;
import jakarta.annotation.PostConstruct;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class JobWorker {
    private final ObjectMapper objectMapper;
    private final RedisTemplate<String, String> redisTemplate;
    private final Map<JobType, JobExecutor> jobExecutorMap;
    private final Map<JobType, Class<?>> jobExecutorClassMap;
    private static final int WORKER_THREAD_COUNT = 5;
    private static final int POLLING_INTERVAL_MS = 100;
    private static final String THREAD_NAME = "DISPATCHER_THREAD";
    private final ExecutorService executor = Executors.newFixedThreadPool(WORKER_THREAD_COUNT);

    public JobWorker(ObjectMapper objectMapper, RedisTemplate<String, String> redisTemplate, List<JobExecutor> jobExecutorList) {
        this.objectMapper = objectMapper;
        this.redisTemplate = redisTemplate;
        this.jobExecutorMap = new HashMap<>();
        this.jobExecutorClassMap = new HashMap<>();

        for (JobExecutor jobExecutor : jobExecutorList) {
            jobExecutorMap.put(jobExecutor.getJobType(), jobExecutor);
        }
        for (JobExecutor jobExecutor : jobExecutorList) {
            jobExecutorClassMap.put(jobExecutor.getJobType(), jobExecutor.getPayLoadType());
        }
    }

    //    private final Map<JobType, JobExecutor<?>> jobExecutorMap;
    @PostConstruct
    public void start() {
        Runnable worker = ()-> {
            while(true) {
                try {
                    String jobJson = redisTemplate.opsForList().rightPop(QueueType.PRIORITY.name());
                    if(jobJson == null) {
                        jobJson = redisTemplate.opsForList().rightPop(QueueType.NORMAL.name());
                    }

                    if(jobJson !=null) {
                        String finalJobJson = jobJson;
                        executor.submit(()-> handleJob(finalJobJson));
                    } else {
                        Thread.sleep(POLLING_INTERVAL_MS);
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

            }

        };
        Thread dispatcherWorker = new Thread(worker);
        dispatcherWorker.setName(THREAD_NAME);
        dispatcherWorker.setDaemon(true);
        dispatcherWorker.start();
        
    }

    private void handleJob(String jobJson) {
        Job job = null;
        try {
            job = objectMapper.readValue(jobJson, Job.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        Class<?> targetClass = jobExecutorClassMap.get(job.getJobType());
//        targetClass.getName()
        JobExecutor jobExecutor = jobExecutorMap.get(job.getJobType());
        jobExecutor.execute(job);
    }

}
