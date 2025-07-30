package com.jobverse.core.service.job;

import com.jobverse.core.entity.Job;
import com.jobverse.core.repository.job.JobsRepository;
import com.jobverse.shared.dto.AbstractJobRequest;
import com.jobverse.shared.dto.JobResultDTO;
import com.jobverse.shared.util.JobRequestFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
    private final JobRequestFactory jobRequestFactory;
    private final JobsRepository jobsRepository;
    @Override
    public JobResultDTO submitJob(AbstractJobRequest abstractJobRequest) {
        AbstractJobRequest request = jobRequestFactory.fromRaw(abstractJobRequest);
        JobResultDTO jobRequestDTO = new JobResultDTO(UUID.randomUUID(), request.toString());
        Job job = new Job();
//        job.setJobId();
        jobsRepository.save(job);
        return jobRequestDTO;
    }
}
