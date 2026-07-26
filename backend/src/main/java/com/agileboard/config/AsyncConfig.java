package com.agileboard.config;

import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class AsyncConfig {

    private final ExecutorService reminderExecutor = Executors.newFixedThreadPool(4);

    @Bean
    public ExecutorService reminderExecutor() {
        return reminderExecutor;
    }

    @PreDestroy
    public void shutdown() {
        reminderExecutor.shutdown();
    }
}
