package com.insurepro_backend.payment.entity;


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
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private Long invoiceId;

    private Double amount;

    private LocalDate paymentDate;

    private String method; // CARD, UPI, NET_BANKING

    private String status; // SUCCESS, FAILED, REFUNDED
}
