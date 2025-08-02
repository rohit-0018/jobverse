package com.jobverse.core.dto;

import com.jobverse.shared.dto.CommonJobRequest;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailJobRequest extends CommonJobRequest {
    private String sender;
    private String recipient;
    private String subject;
    private String body;
}
