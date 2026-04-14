package com.insurepro_backend.payment.controller;



import com.insurepro_backend.payment.dto.InvoiceResponseDTO;
import com.insurepro_backend.payment.entity.Invoice;
import com.insurepro_backend.payment.service.InvoiceService;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")
@Tag(name = "invoice-controller", description = "Invoice Management APIs")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @PostMapping("/generate")
    public InvoiceResponseDTO generateInvoice(
            @RequestParam Long policyId,
            @RequestParam Long customerId,
            @RequestParam String policyType) {

        return service.generateInvoice(policyId, customerId, policyType);
    }

    @GetMapping("/customer/{customerId}")
    public List<Invoice> getInvoices(@PathVariable Long customerId) {
        return service.getInvoicesByCustomer(customerId);
    }
}