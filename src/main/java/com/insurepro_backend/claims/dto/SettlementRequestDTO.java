package com.insurepro_backend.claims.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SettlementRequestDTO {

    private Long claimId;
    private Double amountApproved;
}