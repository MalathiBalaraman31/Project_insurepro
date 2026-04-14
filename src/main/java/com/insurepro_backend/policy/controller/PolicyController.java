package com.insurepro_backend.policy.controller;




import java.time.LocalDate;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.insurepro_backend.policy.dto.PolicyRequestDTO;
import com.insurepro_backend.policy.dto.PolicyResponseDTO;
import com.insurepro_backend.policy.entity.Policy;
import com.insurepro_backend.policy.service.PolicyService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/policies")
@Tag(name = "policy-controller", description = "Policy Management APIs")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @PreAuthorize("hasAnyRole('AGENT','UNDERWRITER')")
    @PostMapping
    public PolicyResponseDTO createPolicy(@RequestBody PolicyRequestDTO dto) {
        return service.createPolicy(dto);
    }

    @GetMapping("/{policyId}")
    public Policy getPolicy(@PathVariable Long policyId) {
        return service.getPolicy(policyId);
    }

    @GetMapping("/customer/{customerId}")
    public List<Policy> getPoliciesByCustomer(@PathVariable Long customerId) {
        return service.getPoliciesByCustomer(customerId);
    }

    @GetMapping("/status/{status}")
    public List<Policy> getPoliciesByStatus(@PathVariable String status) {
        return service.getPoliciesByStatus(status);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{policyId}/cancel")
    public String cancelPolicy(@PathVariable Long policyId) {
        service.cancelPolicy(policyId);
        return "Policy cancelled";
    }

    @PreAuthorize("hasAnyRole('AGENT','UNDERWRITER')")
    @PutMapping("/{policyId}/renew")
    public String renewPolicy(
            @PathVariable Long policyId,
            @RequestParam LocalDate newEndDate) {
        service.renewPolicy(policyId, newEndDate);
        return "Policy renewed";
    }

    @PreAuthorize("hasAnyRole('ADMIN','UNDERWRITER')")
    @PutMapping("/{policyId}/activate")
    public String activatePolicy(@PathVariable Long policyId) {
        service.activatePolicy(policyId);
        return "Policy activated";
    }
}