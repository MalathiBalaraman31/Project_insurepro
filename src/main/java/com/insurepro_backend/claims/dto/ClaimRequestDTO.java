package com.insurepro_backend.claims.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClaimRequestDTO {

    private Long policyId;
    private Long customerId;
    private String claimType;
    private Double amountRequested;
}