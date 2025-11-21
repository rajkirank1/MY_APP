
package com.example.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello(Model model) {
        model.addAttribute("message", "Hello, Spring MVC!");
        return "Hello, Spring Boot!";
    }
    
    @GetMapping("/greeting")
    public String greeting() {
        return "Greetings from another endpoint!";
    }
}
