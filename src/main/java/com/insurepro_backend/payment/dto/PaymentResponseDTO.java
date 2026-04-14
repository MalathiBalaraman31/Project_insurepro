package com.insurepro_backend.payment.dto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentResponseDTO {
    private Long paymentId;
    private String status;
}