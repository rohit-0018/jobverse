package com.jobverse.shared.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobverse.core.dto.EmailJobRequest;
import com.jobverse.shared.dto.AbstractJobRequest;
import com.jobverse.shared.enums.JobType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class JobRequestFactory {
    private final ObjectMapper mapper;

    public AbstractJobRequest fromRaw(AbstractJobRequest abstractJobRequest) {
        JobType type = abstractJobRequest.getType();
        Class<? extends AbstractJobRequest> targetClass = switch (type) {
            case JobType.EMAIL -> EmailJobRequest.class;
//            case JobType.FILE_PROCESSING -> FileProcessJobRequest.class;
            default -> throw new IllegalArgumentException("Unsupported job type: " + type);
        };

        return mapper.convertValue(abstractJobRequest, targetClass);
    }
}
