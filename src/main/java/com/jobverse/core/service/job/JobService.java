package com.jobverse.core.service.job;

import com.jobverse.shared.dto.AbstractJobRequest;
import com.jobverse.shared.dto.JobResultDTO;

public interface JobService {
    JobResultDTO submitJob(AbstractJobRequest abstractJobRequest);
}
