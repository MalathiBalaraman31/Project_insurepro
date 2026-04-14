package com.insurepro_backend.claims.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SettlementResponseDTO {

    private Long settlementId;
    private String status;
}
