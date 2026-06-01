package com.letsplay.controller;

import com.letsplay.model.Product;
import com.letsplay.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> all() {
        return service.getAll();
    }

    @PostMapping
    public Product create(@RequestBody Product p) {
        Object principal = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof com.letsplay.model.User) {
            com.letsplay.model.User u = (com.letsplay.model.User) principal;
            p.setUserId(u.getId());
            return service.create(p);
        }
        throw new RuntimeException("Unauthorized");
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable String id, @RequestBody Product p) {
        Product existing = service.findById(id);
        Object principal = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof com.letsplay.model.User) {
            com.letsplay.model.User u = (com.letsplay.model.User) principal;
            if ("ADMIN".equals(u.getRole()) || (existing.getUserId() != null && existing.getUserId().equals(u.getId()))) {
                return service.update(id, p);
            }
            throw new RuntimeException("Forbidden");
        }
        throw new RuntimeException("Unauthorized");
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        Product existing = service.findById(id);
        Object principal = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof com.letsplay.model.User) {
            com.letsplay.model.User u = (com.letsplay.model.User) principal;
            if ("ADMIN".equals(u.getRole()) || (existing.getUserId() != null && existing.getUserId().equals(u.getId()))) {
                service.delete(id);
                return;
            }
            throw new RuntimeException("Forbidden");
        }
        throw new RuntimeException("Unauthorized");
    }
}
