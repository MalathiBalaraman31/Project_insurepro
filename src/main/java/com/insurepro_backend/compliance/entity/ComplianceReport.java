package com.insurepro_backend.compliance.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ComplianceReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    // Example: CLAIMS, PAYMENTS, FULL_SYSTEM
    private String scope;

    // Stored as JSON-like text
    @Column(columnDefinition = "TEXT")
    private String metrics;

    private LocalDateTime generatedDate;
}