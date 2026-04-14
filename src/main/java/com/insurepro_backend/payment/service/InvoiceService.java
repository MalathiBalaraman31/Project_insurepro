package com.insurepro_backend.payment.service;


import com.insurepro_backend.payment.dto.InvoiceResponseDTO;
import com.insurepro_backend.payment.entity.Invoice;
import com.insurepro_backend.payment.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceRepository repo;
    private final PremiumService premiumService;

    public InvoiceService(InvoiceRepository repo, PremiumService premiumService) {
        this.repo = repo;
        this.premiumService = premiumService;
    }

    public InvoiceResponseDTO generateInvoice(Long policyId, Long customerId, String policyType) {

        double premium = premiumService.calculatePremium(policyType);

        Invoice invoice = new Invoice();
        invoice.setPolicyId(policyId);
        invoice.setCustomerId(customerId);
        invoice.setAmount(premium);
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setStatus("GENERATED");

        Invoice saved = repo.save(invoice);

        InvoiceResponseDTO res = new InvoiceResponseDTO();
        res.setInvoiceId(saved.getInvoiceId());
        res.setAmount(saved.getAmount());
        res.setStatus(saved.getStatus());

        return res;
    }

    public List<Invoice> getInvoicesByCustomer(Long customerId) {
        return repo.findByCustomerId(customerId);
    }
}