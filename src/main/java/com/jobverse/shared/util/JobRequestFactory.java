package com.jobverse.shared.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobverse.shared.dto.CommonJobRequest;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JobRequestFactory {
    private final ObjectMapper mapper;

    public CommonJobRequest fromRaw(CommonJobRequest commonJobRequest) {
//        JobType type = abstractJobRequest.getType();
//        Class<? extends AbstractJobRequest> targetClass = switch (type) {
//            case JobType.EMAIL -> EmailJobRequest.class;
////            case JobType.FILE_PROCESSING -> FileProcessJobRequest.class;
//            default -> throw new IllegalArgumentException("Unsupported job type: " + type);
//        };

//        return mapper.convertValue(abstractJobRequest, targetClass);
        return null;

    }
}
