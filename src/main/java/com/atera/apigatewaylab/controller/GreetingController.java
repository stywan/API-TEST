package com.atera.apigatewaylab.controller;

import com.atera.apigatewaylab.dto.GreetingResponse;
import com.atera.apigatewaylab.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/hello")
    public GreetingResponse hello(@RequestParam(defaultValue = "world") String name) {
        return greetingService.greet(name);
    }

    @GetMapping("/hello/{name}")
    public GreetingResponse helloPath(@PathVariable String name) {
        return greetingService.greet(name);
    }
}
