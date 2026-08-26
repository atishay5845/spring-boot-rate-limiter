package com.example.rate_limiter.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@ConfigurationProperties(prefix = "rate-limiter") // bind properties starting with "rate-limiter" to this class
@Component // mark as a spring component
@Data // generate getters and setters for the fields
public class RateLimiterProperties {
    private long capacity = 10;
    private long refillRate = 5;

    private String apiServerUrl = "http://localhost:8080";

    private int timeout = 5000;

}