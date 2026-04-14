package com.insurepro_backend.customer.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerResponseDTO {

    private Long customerId;
    private String kycStatus;
}