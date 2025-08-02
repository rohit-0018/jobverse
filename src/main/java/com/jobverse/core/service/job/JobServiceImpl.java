package com.jobverse.core.service.job;

import com.jobverse.core.dispatcher.JobDispatcher;
import com.jobverse.core.entity.Job;
import com.jobverse.core.mappers.job.RequestMappers;
import com.jobverse.core.repository.job.JobsRepository;
import com.jobverse.shared.dto.CommonJobRequest;
import com.jobverse.shared.dto.SubmitJobResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
//    private final JobRequestFactory jobRequestFactory;
    private final JobsRepository jobsRepository;
    private final RequestMappers requestMappers;
    private final JobDispatcher jobDispatcher;
    @Override
    public SubmitJobResponse submitJob(CommonJobRequest commonJobRequest) {
        Job job = requestMappers.toJob(commonJobRequest);
//        Job _job = jobsRepository.save(job);
//         jobDispatcher.dispatch(commonJobRequest);
        return requestMappers.toSubmitJobResponse(job);

//        AbstractJobRequest request = jobRequestFactory.fromRaw(abstractJobRequest);
//
//        JobResultDTO jobRequestDTO = new JobResultDTO(UUID.randomUUID(), request.toString());
//        Job job = new Job();
        
//        job.setJobId();
//        jobsRepository.save(job);
//        return jobRequestDTO;
    }
}
