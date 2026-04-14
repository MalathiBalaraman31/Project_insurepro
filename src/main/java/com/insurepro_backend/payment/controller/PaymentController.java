package com.insurepro_backend.payment.controller;

import com.insurepro_backend.payment.dto.*;
import com.insurepro_backend.payment.entity.Payment;
import com.insurepro_backend.payment.service.PaymentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@Tag(name = "payment-controller", description = "Payment Management APIs")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public PaymentResponseDTO makePayment(@RequestBody PaymentRequestDTO dto) {
        return service.makePayment(dto);
    }

    @GetMapping("/invoice/{invoiceId}")
    public List<Payment> getPayments(@PathVariable Long invoiceId) {
        return service.getPaymentsByInvoice(invoiceId);
    }
    @PreAuthorize("hasRole('ADMIN')")
@PostMapping("/{paymentId}/refund")
public String refundPayment(@PathVariable Long paymentId) {
    service.refundPayment(paymentId);
    return "Payment refunded successfully";
}

@GetMapping("/customer/{customerId}")
public List<Payment> getCustomerPayments(@PathVariable Long customerId) {
    return service.getPaymentsByCustomer(customerId);
}
}
