package com.github.nwm516.entheosbackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("api/health")
    public String health() {
        return "Entheos Now backend is alive!";
    }
}

