package com.insurepro_backend.claims.controller;

import com.insurepro_backend.claims.dto.*;
import com.insurepro_backend.claims.entity.Claim;
import com.insurepro_backend.claims.service.ClaimService;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/claims")
@Tag(name = "claims-controller", description = "Claims Management APIs")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    // ✅ CUSTOMER submits claim
    @PreAuthorize("hasRole('CUSTOMER','AGENT')")
    @PostMapping
    public ClaimResponseDTO submitClaim(@RequestBody ClaimRequestDTO dto) {
        return service.submitClaim(dto);
    }

    // ✅ View claim
    @GetMapping("/{claimId}")
    public Claim getClaim(@PathVariable Long claimId) {
        return service.getClaim(claimId);
    }

    // ✅ Claim history
    @GetMapping("/customer/{customerId}")
    public List<Claim> getClaimsByCustomer(@PathVariable Long customerId) {
        return service.getClaimsByCustomer(customerId);
    }

    // ✅ Approve claim
    @PreAuthorize("hasRole('CLAIMS_ADJUSTER')")
    @PutMapping("/{claimId}/approve")
    public String approveClaim(@PathVariable Long claimId) {
        service.approveClaim(claimId);
        return "Claim approved";
    }

    // ✅ Reject claim
    @PreAuthorize("hasRole('CLAIMS_ADJUSTER')")
    @PutMapping("/{claimId}/reject")
    public String rejectClaim(@PathVariable Long claimId) {
        service.rejectClaim(claimId);
        return "Claim rejected";
    }

    // ✅ Settlement
    @PreAuthorize("hasRole('CLAIMS_ADJUSTER')")
    @PostMapping("/settlement")
    public SettlementResponseDTO createSettlement(
            @RequestBody SettlementRequestDTO dto,
            Principal principal) {

        return service.createSettlement(dto, principal.getName());
    }
}