package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;

@Configuration
public class AppConfig {

    @Bean
    public Course course() {
        return new Course("Spring Framework", 3);
    }

    @Bean
    @Autowired
    public Student student() {
        Student s = new Student();
        s.setName("Ria Agarwal");
        // Course will be automatically injected via @Autowired setter
        return s;
    }
}
