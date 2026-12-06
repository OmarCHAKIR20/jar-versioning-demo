package com.example.demo;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Returns a greeting together with the version of the running jar.
 */
@RestController
public class VersionController {

    /** Version from pom.xml, injected through application.properties. */
    @Value("${app.version:unknown}")
    private String version;

    /**
     * Handles GET / with a greeting and the application version.
     * Subclasses may override it to return a different greeting.
     *
     * @return a map with the keys "message" and "version"
     */
    @GetMapping("/")
    public Map<String, String> hello() {
        return Map.of(
                "message", "Hello from jar-versioning-demo",
                "version", version);
    }
}
