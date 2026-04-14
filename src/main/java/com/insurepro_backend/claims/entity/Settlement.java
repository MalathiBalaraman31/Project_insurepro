package com.insurepro_backend.claims.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Settlement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long settlementId;

    @Column(nullable = false)
    private Long claimId;

    private Double amountApproved;

    private String approvedBy; // ADJUSTER / ADMIN

    private LocalDate settlementDate;

    private String status; // APPROVED, PAID
}