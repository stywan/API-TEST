package com.atera.apigatewaylab.service;

import com.atera.apigatewaylab.dto.HealthResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class HealthService {

    public HealthResponse checkHealth() {
        return new HealthResponse("UP", Instant.now().toString());
    }
}
