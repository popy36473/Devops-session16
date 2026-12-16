package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogTestController {

    private static final Logger log = LoggerFactory.getLogger(LogTestController.class);

    @GetMapping("/test/error")
    public String testError() {
        try {
            throw new IllegalStateException("This is a test exception for JSON logging");
        } catch (IllegalStateException ex) {
            log.error("Test exception endpoint was called", ex);
            return "Exception logged as JSON. Check the application console.";
        }
    }
}
