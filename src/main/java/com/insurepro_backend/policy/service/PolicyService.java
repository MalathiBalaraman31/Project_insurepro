package com.insurepro_backend.policy.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.insurepro_backend.compliance.service.AuditService;
import com.insurepro_backend.policy.dto.PolicyRequestDTO;
import com.insurepro_backend.policy.dto.PolicyResponseDTO;
import com.insurepro_backend.policy.entity.Policy;
import com.insurepro_backend.policy.repository.PolicyRepository;

@Service
public class PolicyService {

    private final PolicyRepository repository;
    private final AuditService auditService;

    // ✅ Constructor Injection
    public PolicyService(PolicyRepository repository,
                         AuditService auditService) {
        this.repository = repository;
        this.auditService = auditService;
    }

    // ✅ CREATE POLICY
    public PolicyResponseDTO createPolicy(PolicyRequestDTO dto) {

        Policy policy = new Policy();
        policy.setCustomerId(dto.getCustomerId());
        policy.setPolicyType(dto.getPolicyType());
        policy.setCoverageAmount(dto.getCoverageAmount());
        policy.setStartDate(dto.getStartDate());
        policy.setEndDate(dto.getEndDate());
        policy.setStatus("ACTIVE");

        Policy saved = repository.save(policy);

        // ✅ AUDIT LOG
        auditService.logAction(
                saved.getCustomerId(),
                "POLICY_CREATED",
                "POLICY",
                "SUCCESS"
        );

        PolicyResponseDTO response = new PolicyResponseDTO();
        response.setPolicyId(saved.getPolicyId());
        response.setStatus(saved.getStatus());
        return response;
    }

    // ✅ GET POLICY BY ID
    public Policy getPolicy(Long policyId) {
        return repository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
    }

    // ✅ GET POLICIES BY CUSTOMER
    public List<Policy> getPoliciesByCustomer(Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    // ✅ GET POLICIES BY STATUS
    public List<Policy> getPoliciesByStatus(String status) {
        return repository.findByStatus(status);
    }

    // ✅ CANCEL POLICY
    public void cancelPolicy(Long policyId) {
        Policy policy = getPolicy(policyId);
        policy.setStatus("CANCELLED");
        repository.save(policy);

        // ✅ AUDIT LOG
        auditService.logAction(
                policy.getCustomerId(),
                "POLICY_CANCELLED",
                "POLICY",
                "SUCCESS"
        );
    }

    // ✅ RENEW POLICY
    public void renewPolicy(Long policyId, LocalDate newEndDate) {
        Policy policy = getPolicy(policyId);
        policy.setEndDate(newEndDate);
        repository.save(policy);

        // ✅ AUDIT LOG
        auditService.logAction(
                policy.getCustomerId(),
                "POLICY_RENEWED",
                "POLICY",
                "SUCCESS"
        );
    }

    // ✅ ACTIVATE POLICY
    public void activatePolicy(Long policyId) {
        Policy policy = getPolicy(policyId);
        policy.setStatus("ACTIVE");
        repository.save(policy);

        // ✅ AUDIT LOG
        auditService.logAction(
                policy.getCustomerId(),
                "POLICY_ACTIVATED",
                "POLICY",
                "SUCCESS"
        );
    }
}