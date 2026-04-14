package com.insurepro_backend.compliance.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.insurepro_backend.compliance.entity.ComplianceReport;
import com.insurepro_backend.compliance.service.ComplianceService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/compliance")
@Tag(name = "compliance-controller", description = "Compliance & Audit APIs")
public class ComplianceController {

    private final ComplianceService service;

    public ComplianceController(ComplianceService service) {
        this.service = service;
    }

    // ✅ Generate compliance report (ADMIN only)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/generate")
    public ComplianceReport generateReport(
            @RequestParam String scope) {

        return service.generateReport(scope);
    }

    // ✅ View compliance report by ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{reportId}")
    public ComplianceReport getReport(@PathVariable Long reportId) {
        return service.getReport(reportId);
    }
}
