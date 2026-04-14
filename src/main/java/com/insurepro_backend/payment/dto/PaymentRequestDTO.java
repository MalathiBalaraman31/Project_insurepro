package com.insurepro_backend.payment.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDTO {
    private Long invoiceId;
    private Double amount;
    private String method;
}
