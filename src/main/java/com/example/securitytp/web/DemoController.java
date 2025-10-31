package com.example.securitytp.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simple demo endpoints protected by role-based security.
 */
@RestController
public class DemoController {

    @GetMapping("/")
    public String home() {
        return "Welcome to the homepage (login required)";
    }

    @GetMapping("/user/home")
    public String userHome() {
        return "Hello USER!";
    }

    @GetMapping("/admin/home")
    public String adminHome() {
        return "Hello ADMIN!";
    }
}
