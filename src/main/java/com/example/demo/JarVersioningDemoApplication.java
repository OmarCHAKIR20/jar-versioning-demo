package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the application.
 */
@SpringBootApplication
public class JarVersioningDemoApplication {

    /**
     * Only Spring creates this class, so the constructor is not public.
     */
    protected JarVersioningDemoApplication() {
    }


    /**
     * Starts the application.
     *
     * @param args command-line arguments passed to Spring Boot
     */
    public static void main(final String[] args) {
        SpringApplication.run(JarVersioningDemoApplication.class, args);
    }
}
