package com.ebank.core.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/agent/ping")
    public String agentPing() {
        return "agent ok";
    }

    @GetMapping("/client/ping")
    public String clientPing() {
        return "client ok";
    }
}
