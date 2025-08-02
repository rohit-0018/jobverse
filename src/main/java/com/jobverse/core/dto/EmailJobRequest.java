package com.jobverse.core.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailJobRequest {
    private String sender;
    private String recipient;
    private String subject;
    private String body;
}
