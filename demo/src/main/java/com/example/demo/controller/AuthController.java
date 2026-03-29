package com.example.demo.controller;

import com.example.demo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestParam String username) {

        // 🔥 TEMP LOGIC (for testing)
        if (username.equals("admin")) {
            return jwtUtil.generateToken(username, "ROLE_ADMIN");
        } else {
            return jwtUtil.generateToken(username, "ROLE_USER");
        }
    }
}