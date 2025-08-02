package com.jobverse.shared.dto;

import com.fasterxml.jackson.databind.JsonNode;
import com.jobverse.shared.enums.JobStatus;
import com.jobverse.shared.enums.JobType;
import lombok.Builder;

import java.util.UUID;
@Builder
public record SubmitJobResponse(UUID jobId, JobStatus status, JsonNode requestPayload, JobType jobType) {
}
