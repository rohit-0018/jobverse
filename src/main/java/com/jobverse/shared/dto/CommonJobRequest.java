package com.jobverse.shared.dto;

import com.fasterxml.jackson.databind.JsonNode;
import com.jobverse.shared.enums.JobType;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class CommonJobRequest {
    protected UUID correlationId;
    protected JobType jobType;
    protected String requestedBy;
    protected Instant requestedAt;
    protected Integer priority;
    protected Instant scheduledAt;
    protected JsonNode payload;
}
