package com.jobverse.shared.dto;

import com.jobverse.shared.enums.JobStatus;

public record JobResponse(String jobId, String correlationId, JobStatus status) {
}
