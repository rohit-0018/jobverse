package com.jobverse.core.executors;

import com.jobverse.core.dto.EmailJobRequest;
import com.jobverse.core.entity.Job;
import com.jobverse.shared.enums.JobType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
@Slf4j
@Component
public class EmailJobExecutor implements JobExecutor {
    @Override
    public void execute(Job JobData) {
      log.info("Email job request successeded");
    }
    @Override
    public JobType getJobType() {
        return JobType.EMAIL;
    }
    @Override
    public Class getPayLoadType() {
       return EmailJobRequest.class;
    }
}
