package com.insurepro_backend.payment.repository;

import com.insurepro_backend.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByInvoiceId(Long invoiceId);

    // ✅ ADD THIS
    long countByStatus(String status);
}