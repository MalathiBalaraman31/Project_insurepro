package com.insurepro_backend.payment.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceResponseDTO {
    private Long invoiceId;
    private Double amount;
    private String status;
}