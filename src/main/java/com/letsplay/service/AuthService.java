package com.letsplay.service;

import com.letsplay.model.User;
import com.letsplay.repository.UserRepository;
import com.letsplay.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository repo;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository repo, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public String login(String email, String password) {
        Optional<User> u = repo.findByEmail(email);

        if (u.isPresent() && passwordEncoder.matches(password, u.get().getPassword())) {
            return jwtUtil.generateToken(email, u.get().getRole());
        }

        return null;
    }
}
