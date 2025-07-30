package com.jobverse.shared.dto;

import com.jobverse.shared.enums.JobPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.Map;

public record JobRequestDTO(@NotBlank String type, @NotNull Map<String, Object> payload, @NotBlank String requestedBy, @NotNull JobPriority priority, Instant requestedAt) {

}
