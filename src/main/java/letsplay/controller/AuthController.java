package com.letsplay.controller;

import com.letsplay.dto.LoginRequest;
import com.letsplay.model.User;
import com.letsplay.service.AuthService;
import com.letsplay.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User u) {
        return userService.register(u);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest r) {
        return authService.login(r.email, r.password);
    }
}