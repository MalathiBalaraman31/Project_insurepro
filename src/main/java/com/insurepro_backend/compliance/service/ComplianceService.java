package com.insurepro_backend.compliance.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.insurepro_backend.compliance.entity.ComplianceReport;
import com.insurepro_backend.compliance.repository.ComplianceReportRepository;
import com.insurepro_backend.policy.repository.PolicyRepository;
import com.insurepro_backend.claims.repository.ClaimRepository;
import com.insurepro_backend.payment.repository.PaymentRepository;

@Service
public class ComplianceService {

    private final ComplianceReportRepository complianceRepo;
    private final PolicyRepository policyRepo;
    private final ClaimRepository claimRepo;
    private final PaymentRepository paymentRepo;

    public ComplianceService(
            ComplianceReportRepository complianceRepo,
            PolicyRepository policyRepo,
            ClaimRepository claimRepo,
            PaymentRepository paymentRepo) {

        this.complianceRepo = complianceRepo;
        this.policyRepo = policyRepo;
        this.claimRepo = claimRepo;
        this.paymentRepo = paymentRepo;
    }

    public ComplianceReport generateReport(String scope) {

        long totalPolicies = policyRepo.count();
        long activePolicies = policyRepo.countByStatus("ACTIVE");

        long totalClaims = claimRepo.count();
        long rejectedClaims = claimRepo.countByStatus("REJECTED");

        long totalPayments = paymentRepo.count();
        long totalRefunds = paymentRepo.countByStatus("REFUNDED");

        String metrics = """
        {
          "totalPolicies": %d,
          "activePolicies": %d,
          "totalClaims": %d,
          "rejectedClaims": %d,
          "totalPayments": %d,
          "totalRefunds": %d
        }
        """.formatted(
                totalPolicies,
                activePolicies,
                totalClaims,
                rejectedClaims,
                totalPayments,
                totalRefunds
        );

        ComplianceReport report = new ComplianceReport();
        report.setScope(scope);
        report.setMetrics(metrics);
        report.setGeneratedDate(LocalDateTime.now());

        return complianceRepo.save(report);
    }

    public ComplianceReport getReport(Long reportId) {
        return complianceRepo.findById(reportId)
                .orElseThrow(() ->
                        new RuntimeException("Compliance report not found"));
    }
}