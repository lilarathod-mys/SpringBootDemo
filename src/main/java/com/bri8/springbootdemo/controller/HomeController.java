package com.bri8.springbootdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bri8.springbootdemo.config.AppProperties;

@Controller
public class HomeController {
    private final AppProperties appProperties;

    public HomeController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("welcomeMessage", appProperties.getWelcome().getMessage());
        model.addAttribute("trainerName", appProperties.getTrainer().getName());
        return "index";
    }
}