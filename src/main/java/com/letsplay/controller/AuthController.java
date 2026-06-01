package com.letsplay.controller;

import com.letsplay.dto.LoginRequest;
import com.letsplay.dto.RegisterRequest;
import com.letsplay.model.User;
import com.letsplay.service.AuthService;
import com.letsplay.service.UserService;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<User> register(@RequestBody RegisterRequest r) {
        User u = new User();
        u.setName(r.name);
        u.setEmail(r.email);
        u.setPassword(r.password);
        User saved = userService.register(u);
        saved.setPassword(null);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest r) {
        String token = authService.login(r.email, r.password);
        if (token == null) return ResponseEntity.status(401).build();
        return ResponseEntity.ok(token);
    }
}
