package com.jobverse.core.service.job;

import com.jobverse.core.dispatcher.JobDispatcherService;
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
    private final JobDispatcherService jobDispatcherService;

    @Override
    public SubmitJobResponse submitJob(CommonJobRequest commonJobRequest) {
        Job job = requestMappers.toJob(commonJobRequest);
        Job savedJob = jobsRepository.save(job);
        jobDispatcherService.dispatch(savedJob);
        return requestMappers.toSubmitJobResponse(savedJob);
    }
}
