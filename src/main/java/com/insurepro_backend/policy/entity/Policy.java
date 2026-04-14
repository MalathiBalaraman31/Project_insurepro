package com.insurepro_backend.policy.entity;



import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long policyId;

    private Long customerId;

    private String policyType;

    private Double coverageAmount;

    private LocalDate startDate;

    private LocalDate endDate;

    private String status; // ACTIVE, CANCELLED, EXPIRED

}