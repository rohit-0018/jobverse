package com.jobverse.core.dto;

import com.jobverse.shared.dto.AbstractJobRequest;
import com.jobverse.shared.enums.JobType;

public class EmailJobRequest extends AbstractJobRequest {
    private String sender;
    private String recipient;
    private String subject;
    private String body;

    @Override
    public JobType getType() {
        return JobType.EMAIL;
    }

    @Override
    public void validate() {
//    Validated
    }
}
