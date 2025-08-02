package com.jobverse.core.executors;

import com.jobverse.core.dto.EmailJobRequest;
import com.jobverse.shared.enums.JobType;
import org.springframework.stereotype.Component;

@Component
public class EmailJobExecutor implements JobExecutor<EmailJobRequest> {
    @Override
    public void execute(EmailJobRequest JobData) {
        
    }
    @Override
    public JobType getJobType() {
        return JobType.EMAIL;
    }
    @Override
    public Class<EmailJobRequest> getPayLoadType() {
       return EmailJobRequest.class;
    }
}
