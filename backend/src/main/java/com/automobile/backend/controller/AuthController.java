package com.automobile.backend.controller;

import com.automobile.backend.model.User;
import com.automobile.backend.service.AuthService;
import com.automobile.backend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return authService.signup(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> body) {
        Optional<User> user = authService.login(body.get("email"), body.get("password"));
        if (user.isPresent()) {
            // Generate JWT token
            return jwtUtil.generateToken(user.get().getEmail());
        }
        return "Invalid credentials!";
    }
}
