package com.jobverse.core.dispatcher;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobverse.core.entity.Job;
import com.jobverse.core.executors.JobExecutor;
import com.jobverse.shared.enums.QueueType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class JobDispatcherService {
    private final ObjectMapper objectMapper;
    private final RedisTemplate<String, String> redisTemplate;

//    private final Map<JobType, JobExecutor<?>> jobExecutorMap;

    JobDispatcherService(ObjectMapper objectMapper, List<JobExecutor> jobExecutorList, RedisTemplate<String, String> redisTemplate) {
        this.objectMapper = objectMapper;
        this.redisTemplate = redisTemplate;
//        this.jobExecutorMap = new HashMap<>();
//        for (JobExecutor<?> jobExecutor : jobExecutorList) {
//            jobExecutorMap.put(jobExecutor.getJobType(), jobExecutor);
//        }
    }

    public void dispatch(Job jobRequest) {
        try {
            String jobJson = objectMapper.writeValueAsString(jobRequest);
            String queueType = jobRequest.getPriority() ? QueueType.PRIORITY.name() : QueueType.NORMAL.name();
            redisTemplate.opsForList().leftPush(queueType, jobJson);
            log.info("Job dispatched to {} with json {}", queueType, jobJson);
        } catch (Exception ex) {
            log.info("Error occurred during dispatch", ex);
        }
    }


//    public void dispatch(CommonJobRequest jobRequest) {
//        JobType jobType = jobRequest.getJobType();
//        Class<?> targetClass = switch(jobType) {
//            case JobType.EMAIL -> EmailJobRequest.class;
//            default -> throw new IllegalArgumentException("Unsupported job type: " + jobType);
//        };
//        Object jobData = objectMapper.convertValue(jobRequest.getPayload(), targetClass);
//        System.out.println(jobData);
//    }
}
