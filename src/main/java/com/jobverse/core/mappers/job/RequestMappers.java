package com.jobverse.core.mappers.job;

import com.jobverse.core.entity.Job;
import com.jobverse.shared.dto.CommonJobRequest;
import com.jobverse.shared.dto.SubmitJobResponse;
import com.jobverse.shared.enums.JobStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

//import org.mapstruct.Mapper;
//
//@Mapper()
@Component
public class RequestMappers {
    public Job toJob(CommonJobRequest commonJobRequest) {
        Job job = Job.builder()
                .jobType(commonJobRequest.getJobType())
                .requestPayload(commonJobRequest.getPayload())
                .priority(commonJobRequest.getPriority())
                .status(JobStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        if(commonJobRequest.getCorrelationId() != null) {
           job.setCorrelationId(UUID.randomUUID());
        }
        return job;
    }

    public SubmitJobResponse toSubmitJobResponse(Job job) {
       return SubmitJobResponse
                .builder()
                .jobId(job.getJobId())
                .jobType(job.getJobType())
                .status(job.getStatus())
                .requestPayload(job.getRequestPayload())
                .build();

    }
}
