package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class VersionUncoveredController {

    @Value("${app.version:unknown}")
    private String version;

    @GetMapping("/")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from jar-versioning-demo", "version", version);
    }
}
