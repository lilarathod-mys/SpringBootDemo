package com.bri8.springbootdemo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private Welcome welcome = new Welcome();
    private Trainer trainer = new Trainer();

    public Welcome getWelcome() { return welcome; }
    public void setWelcome(Welcome welcome) { this.welcome = welcome; }
    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }

    public static class Welcome {
        private String message;
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    public static class Trainer {
        private String name;
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
}