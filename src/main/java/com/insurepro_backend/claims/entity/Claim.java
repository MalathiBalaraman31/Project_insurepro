package com.insurepro_backend.claims.entity;

import java.time.LocalDate;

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
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long claimId;

    @Column(nullable = false)
    private Long policyId;

    @Column(nullable = false)
    private Long customerId;

    private LocalDate claimDate;

    private String claimType;

    private String status; // SUBMITTED, APPROVED, REJECTED, SETTLED

    private Double amountRequested;
}