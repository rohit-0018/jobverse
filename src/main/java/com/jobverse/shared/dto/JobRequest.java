package com.jobverse.shared.dto;

import com.jobverse.shared.enums.JobType;

import java.util.UUID;

public interface JobRequest {
    JobType getType(); // Used to populate `jobType` in the Jobs entity
    UUID getCorrelationId();
    void validate();
}
