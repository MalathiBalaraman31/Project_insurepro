package com.insurepro_backend.claims.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClaimResponseDTO {

    private Long claimId;
    private String status;
}