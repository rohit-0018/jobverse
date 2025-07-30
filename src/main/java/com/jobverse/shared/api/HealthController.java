package com.jobverse.shared.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/actuator")
public class HealthController {
    private static final String RUNNING = "Running...";
    private static final String HEALTH_INFO_MESSAGE = "You will get health info soon";

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok(RUNNING);
    }

    @GetMapping("/info")
    public ResponseEntity<String> healthInfo() {
        return ResponseEntity.ok(HEALTH_INFO_MESSAGE);
    }
}
