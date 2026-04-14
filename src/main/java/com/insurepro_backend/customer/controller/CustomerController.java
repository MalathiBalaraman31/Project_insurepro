package com.insurepro_backend.customer.controller;

import com.insurepro_backend.customer.dto.*;
import com.insurepro_backend.customer.entity.Customer;
import com.insurepro_backend.customer.service.CustomerService;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@Tag(name = "customer-controller", description = "Customer Management APIs")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @PostMapping
    public CustomerResponseDTO createCustomer(@RequestBody CustomerRequestDTO dto) {
        return service.createCustomer(dto);
    }

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @GetMapping("/{customerId}")
    public Customer getCustomer(@PathVariable Long customerId) {
        return service.getCustomer(customerId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @PutMapping("/{customerId}")
    public String updateCustomer(
            @PathVariable Long customerId,
            @RequestBody CustomerRequestDTO dto) {
        service.updateCustomer(customerId, dto);
        return "Customer updated";
    }

    

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{customerId}")
    public String deleteCustomer(@PathVariable Long customerId) {
        service.deleteCustomer(customerId);
        return "Customer deleted successfully";
    }
}