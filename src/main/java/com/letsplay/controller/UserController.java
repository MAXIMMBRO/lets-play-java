package com.letsplay.controller;

import com.letsplay.model.User;
import com.letsplay.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<User> all() {
        Object p = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (p instanceof com.letsplay.model.User) {
            com.letsplay.model.User u = (com.letsplay.model.User) p;
            if ("ADMIN".equals(u.getRole())) {
                List<User> users = repo.findAll();
                users.forEach(x -> x.setPassword(null));
                return users;
            }
            throw new RuntimeException("Forbidden");
        }
        throw new RuntimeException("Unauthorized");
    }
}
