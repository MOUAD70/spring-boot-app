package com.example.task_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Web Controller
public class GreetingController {

    @GetMapping("/greeting") // Map the HTTP GET request to /greeting
    public String greeting() {
        return "Welcome to Spring Boot APP";
    }

}
