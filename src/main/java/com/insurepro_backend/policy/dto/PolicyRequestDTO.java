package com.insurepro_backend.policy.dto;



import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter

public class PolicyRequestDTO {

    private Long customerId;
    private String policyType;
    private Double coverageAmount;
    private LocalDate startDate;
    private LocalDate endDate;

    
}