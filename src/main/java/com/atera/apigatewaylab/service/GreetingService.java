package com.atera.apigatewaylab.service;

import com.atera.apigatewaylab.dto.GreetingResponse;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public GreetingResponse greet(String name) {
        return new GreetingResponse("Hello, " + name + "!");
    }
}
