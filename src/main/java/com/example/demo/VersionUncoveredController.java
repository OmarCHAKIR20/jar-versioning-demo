package com.example.demo;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Second endpoint, used to practice test coverage in SonarQube.
 */
@RestController
public class VersionUncoveredController {

    /**
     * Handles GET /uncovered-test with a greeting.
     * Subclasses may override it to return a different greeting.
     *
     * @return a map with the key "message"
     */
    @GetMapping("/uncovered-test")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from jar-versioning-demo");
    }
}
