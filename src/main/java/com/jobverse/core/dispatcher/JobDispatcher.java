package com.jobverse.core.dispatcher;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobverse.core.dto.EmailJobRequest;
import com.jobverse.core.executors.JobExecutor;
import com.jobverse.shared.dto.CommonJobRequest;
import com.jobverse.shared.enums.JobType;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Component
public class JobDispatcher {
    private final ObjectMapper objectMapper;
    private final Map<JobType, JobExecutor<?>> jobExecutorMap;

    JobDispatcher(ObjectMapper objectMapper, List<JobExecutor<?>> jobExecutorList) {
        this.objectMapper = objectMapper;
        this.jobExecutorMap = new HashMap<>();
        for (JobExecutor<?> jobExecutor : jobExecutorList) {
            jobExecutorMap.put(jobExecutor.getJobType(), jobExecutor);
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
