package com.bri8.springbootdemo.runner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    @Override
    public void run(String... args) {
        log.info("SpringBootDemo started. CommandLineRunner executed.");
        log.info("Try: http://localhost:8081/ or http://localhost:8081/api/hello");
    }
}