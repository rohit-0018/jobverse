package com.jobverse.core.executors;

import com.jobverse.core.entity.Job;
import com.jobverse.shared.enums.JobType;

public interface JobExecutor {
    public void execute(Job JobData);
    JobType getJobType();
    Class<Job> getPayLoadType();
}
