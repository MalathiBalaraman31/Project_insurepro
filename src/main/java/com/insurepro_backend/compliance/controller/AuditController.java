package com.insurepro_backend.compliance.controller;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.insurepro_backend.compliance.entity.AuditLog;
import com.insurepro_backend.compliance.service.AuditService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/compliance/audit")
@Tag(name = "audit-controller", description = "Audit & Exception APIs")
public class AuditController {

    private final AuditService service;

    public AuditController(AuditService service) {
        this.service = service;
    }

    // ✅ Audit log review
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/logs")
    public List<AuditLog> getAllLogs() {
        return service.getAllLogs();
    }

    // ✅ Exception tracking
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/logs/exceptions")
    public List<AuditLog> getExceptionLogs() {
        return service.getExceptionLogs();
    }
}