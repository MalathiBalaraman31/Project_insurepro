package com.insurepro_backend.test.controller;



import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/test")
@Tag(name = "test-controller", description = "RBAC test APIs")
public class TestController {

    // ✅ Any logged-in user
    @GetMapping("/any-authenticated")
    public String anyAuthenticated() {
        return "Any authenticated user can access this";
    }

    // ✅ Only AGENT role
    @PreAuthorize("hasRole('AGENT')")
    @GetMapping("/agent")
    public String agentOnly() {
        return "Agent access granted";
    }

    // ✅ Only ADMIN role
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminOnly() {
        return "Admin access granted";
    }
}
