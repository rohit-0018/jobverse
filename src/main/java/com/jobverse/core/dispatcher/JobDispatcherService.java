package com.jobverse.core.dispatcher;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobverse.core.entity.Job;
import com.jobverse.shared.enums.QueueType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class JobDispatcherService {
    private final ObjectMapper objectMapper;
    private final RedisTemplate<String, String> redisTemplate;

    JobDispatcherService(ObjectMapper objectMapper, RedisTemplate<String, String> redisTemplate) {
        this.objectMapper = objectMapper;
        this.redisTemplate = redisTemplate;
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
}
