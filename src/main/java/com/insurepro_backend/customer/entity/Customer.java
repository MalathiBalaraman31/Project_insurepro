package com.insurepro_backend.customer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(nullable = false)
    private Long userId;

    private String name;

    private LocalDate dob;

    private String contactInfo;

     // PENDING, VERIFIED, REJECTED
}