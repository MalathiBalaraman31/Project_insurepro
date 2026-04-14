package com.insurepro_backend.compliance.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;

    private Long userId;

    // LOGIN, POLICY_CREATED, CLAIM_REJECTED, PAYMENT_REFUND
    private String action;

    // AUTH, POLICY, CLAIMS, PAYMENT, INVOICE
    private String module;

    // SUCCESS / FAILURE
    private String status;

    private LocalDateTime timestamp;
}