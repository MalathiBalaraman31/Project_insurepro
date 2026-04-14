package com.insurepro_backend.payment.service;

import com.insurepro_backend.payment.dto.*;
import com.insurepro_backend.payment.entity.*;
import com.insurepro_backend.payment.repository.*;
import com.insurepro_backend.compliance.service.AuditService;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final InvoiceRepository invoiceRepo;
    private final AuditService auditService;

    public PaymentService(PaymentRepository paymentRepo,
                          InvoiceRepository invoiceRepo,
                          AuditService auditService) {
        this.paymentRepo = paymentRepo;
        this.invoiceRepo = invoiceRepo;
        this.auditService = auditService;
    }

    // ✅ Make payment
    public PaymentResponseDTO makePayment(PaymentRequestDTO dto) {

        Invoice invoice = invoiceRepo.findById(dto.getInvoiceId())
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        Payment payment = new Payment();
        payment.setInvoiceId(dto.getInvoiceId());
        payment.setAmount(dto.getAmount());
        payment.setMethod(dto.getMethod());
        payment.setPaymentDate(LocalDate.now());
        payment.setStatus("SUCCESS");

        Payment saved = paymentRepo.save(payment);

        invoice.setStatus("PAID");
        invoiceRepo.save(invoice);

        // ✅ AUDIT LOG
        auditService.logAction(
                invoice.getCustomerId(),
                "PAYMENT_SUCCESS",
                "PAYMENT",
                "SUCCESS"
        );

        PaymentResponseDTO res = new PaymentResponseDTO();
        res.setPaymentId(saved.getPaymentId());
        res.setStatus(saved.getStatus());

        return res;
    }

    public List<Payment> getPaymentsByInvoice(Long invoiceId) {
        return paymentRepo.findByInvoiceId(invoiceId);
    }

    // ✅ Refund payment (ADMIN)
    public void refundPayment(Long paymentId) {

        Payment payment = paymentRepo.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("REFUNDED");
        paymentRepo.save(payment);

        // ✅ AUDIT LOG
        auditService.logAction(
                null,
                "PAYMENT_REFUNDED",
                "PAYMENT",
                "SUCCESS"
        );
    }

    // ✅ Payment history by customer
    public List<Payment> getPaymentsByCustomer(Long customerId) {

        List<Invoice> invoices = invoiceRepo.findByCustomerId(customerId);

        List<Long> invoiceIds = invoices.stream()
                .map(Invoice::getInvoiceId)
                .toList();

        return paymentRepo.findAll().stream()
                .filter(p -> invoiceIds.contains(p.getInvoiceId()))
                .toList();
    }
}