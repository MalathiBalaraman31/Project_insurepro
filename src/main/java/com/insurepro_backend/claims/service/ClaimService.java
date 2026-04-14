package com.insurepro_backend.claims.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.insurepro_backend.claims.dto.ClaimRequestDTO;
import com.insurepro_backend.claims.dto.ClaimResponseDTO;
import com.insurepro_backend.claims.dto.SettlementRequestDTO;
import com.insurepro_backend.claims.dto.SettlementResponseDTO;
import com.insurepro_backend.claims.entity.Claim;
import com.insurepro_backend.claims.entity.Settlement;
import com.insurepro_backend.claims.repository.ClaimRepository;
import com.insurepro_backend.claims.repository.SettlementRepository;
import com.insurepro_backend.compliance.service.AuditService;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final SettlementRepository settlementRepository;
    private final AuditService auditService;

    public ClaimService(ClaimRepository claimRepository,
                        SettlementRepository settlementRepository,
                        AuditService auditService) {
        this.claimRepository = claimRepository;
        this.settlementRepository = settlementRepository;
        this.auditService = auditService;
    }

    // ✅ Submit claim (CUSTOMER)
    public ClaimResponseDTO submitClaim(ClaimRequestDTO dto) {

        Claim claim = new Claim();
        claim.setPolicyId(dto.getPolicyId());
        claim.setCustomerId(dto.getCustomerId());
        claim.setClaimType(dto.getClaimType());
        claim.setAmountRequested(dto.getAmountRequested());
        claim.setClaimDate(LocalDate.now());
        claim.setStatus("SUBMITTED");

        Claim saved = claimRepository.save(claim);

        // ✅ AUDIT LOG
        auditService.logAction(
                saved.getCustomerId(),
                "CLAIM_SUBMITTED",
                "CLAIMS",
                "SUCCESS"
        );

        ClaimResponseDTO response = new ClaimResponseDTO();
        response.setClaimId(saved.getClaimId());
        response.setStatus(saved.getStatus());

        return response;
    }

    // ✅ Approve claim
    public void approveClaim(Long claimId) {
        Claim claim = getClaim(claimId);
        claim.setStatus("APPROVED");
        claimRepository.save(claim);

        // ✅ AUDIT LOG
        auditService.logAction(
                claim.getCustomerId(),
                "CLAIM_APPROVED",
                "CLAIMS",
                "SUCCESS"
        );
    }

    // ✅ Reject claim
    public void rejectClaim(Long claimId) {
        Claim claim = getClaim(claimId);
        claim.setStatus("REJECTED");
        claimRepository.save(claim);

        // ✅ AUDIT LOG (EXCEPTION)
        auditService.logAction(
                claim.getCustomerId(),
                "CLAIM_REJECTED",
                "CLAIMS",
                "FAILURE"
        );
    }

    // ✅ Create settlement
    public SettlementResponseDTO createSettlement(SettlementRequestDTO dto,
                                                   String approvedBy) {

        Settlement settlement = new Settlement();
        settlement.setClaimId(dto.getClaimId());
        settlement.setAmountApproved(dto.getAmountApproved());
        settlement.setApprovedBy(approvedBy);
        settlement.setSettlementDate(LocalDate.now());
        settlement.setStatus("APPROVED");

        Settlement saved = settlementRepository.save(settlement);

        Claim claim = getClaim(dto.getClaimId());
        claim.setStatus("SETTLED");
        claimRepository.save(claim);

        // ✅ AUDIT LOG
        auditService.logAction(
                claim.getCustomerId(),
                "CLAIM_SETTLED",
                "CLAIMS",
                "SUCCESS"
        );

        SettlementResponseDTO response = new SettlementResponseDTO();
        response.setSettlementId(saved.getSettlementId());
        response.setStatus(saved.getStatus());

        return response;
    }

    public Claim getClaim(Long claimId) {
        return claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));
    }

    public List<Claim> getClaimsByCustomer(Long customerId) {
        return claimRepository.findByCustomerId(customerId);
    }
}