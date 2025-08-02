package com.jobverse.core.executors;

import com.jobverse.shared.enums.JobType;

public interface JobExecutor<T> {
    public void execute(T JobData);
    JobType getJobType();
    Class<T> getPayLoadType();
}
