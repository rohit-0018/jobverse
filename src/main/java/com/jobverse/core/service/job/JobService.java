package com.jobverse.core.service.job;

import com.jobverse.shared.dto.CommonJobRequest;
import com.jobverse.shared.dto.SubmitJobResponse;

public interface JobService {
    SubmitJobResponse submitJob(CommonJobRequest commonJobRequest);
}
