package com.agileboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AgileboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgileboardApplication.class, args);
    }
}
