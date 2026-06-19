package com.finance.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/register")
    public String register() {
        return "Registration endpoint - to be implemented";
    }

    @PostMapping("/login")
    public String login() {
        return "Login endpoint - to be implemented";
    }
}
