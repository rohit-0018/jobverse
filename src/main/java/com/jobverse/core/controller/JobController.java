package com.jobverse.core.controller;

import com.jobverse.core.service.job.JobService;
import com.jobverse.shared.dto.CommonJobRequest;
import com.jobverse.shared.dto.SubmitJobResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/job")
public class JobController {
    private final JobService jobService;

    @PostMapping
    public ResponseEntity<SubmitJobResponse> submitJob(@RequestBody @Valid CommonJobRequest jobRequest) {
        return ResponseEntity.ok(jobService.submitJob(jobRequest));
    }
}
