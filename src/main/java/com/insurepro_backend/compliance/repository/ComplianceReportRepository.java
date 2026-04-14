package com.insurepro_backend.compliance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurepro_backend.compliance.entity.ComplianceReport;

public interface ComplianceReportRepository
        extends JpaRepository<ComplianceReport, Long> {
}