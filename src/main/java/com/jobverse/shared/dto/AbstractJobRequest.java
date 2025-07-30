package com.jobverse.shared.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.jobverse.core.dto.EmailJobRequest;
import com.jobverse.shared.enums.JobType;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "jobType", // This field must be in the incoming JSON
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = EmailJobRequest.class, name = "EMAIL"),
//        @JsonSubTypes.Type(value = FileProcessingJobRequest.class, name = "FILE_PROCESS")
})

public abstract class AbstractJobRequest implements JobRequest {
    // Common metadata all job requests should provide
    protected UUID correlationId;       // Optional, can be auto-generated server-side if not provided
    protected String requestedBy;       // Typically a user ID or service name
    protected Instant requestedAt;      // Optional, fallback to now() if null
    protected Integer priority;         // Optional field, 0 (lowest) to N (highest)
    protected Instant scheduledAt;      // Optional field for delayed execution

    // Abstract methods for polymorphic behavior
    public abstract JobType getType();  // Determines the type of the job
    public abstract void validate();    // Validates subclass-specific fields
}
