package ru.hogwarts.school.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "Hogwarts School of Magic API is running!";
    }

    @GetMapping("/test")
    public String test() {
        return "Test endpoint is working! Go to /avatar endpoints for homework";
    }
}