package com.bri8.springbootdemo.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bri8.springbootdemo.config.AppProperties;

@RestController
@RequestMapping("/api")
public class HelloRestController {
    private final AppProperties appProperties;

    public HelloRestController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @GetMapping("/hello")
    public Map<String, Object> hello(@RequestParam(name = "name", defaultValue = "Student") String name) {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("message", "Hello " + name);
        res.put("app", "SpringBootDemo");
        res.put("trainer", appProperties.getTrainer().getName());
        return res;
    }

    @GetMapping("/config")
    public Map<String, Object> config() {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("welcomeMessage", appProperties.getWelcome().getMessage());
        res.put("trainerName", appProperties.getTrainer().getName());
        return res;
    }
}