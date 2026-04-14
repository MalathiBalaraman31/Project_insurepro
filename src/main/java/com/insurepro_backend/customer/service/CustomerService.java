package com.insurepro_backend.customer.service;

import com.insurepro_backend.customer.dto.*;
import com.insurepro_backend.customer.entity.Customer;
import com.insurepro_backend.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public CustomerResponseDTO createCustomer(CustomerRequestDTO dto) {

        Customer customer = new Customer();
        customer.setUserId(dto.getUserId());
        customer.setName(dto.getName());
        customer.setDob(dto.getDob());
        customer.setContactInfo(dto.getContactInfo());
        

        Customer saved = repository.save(customer);

        CustomerResponseDTO response = new CustomerResponseDTO();
        response.setCustomerId(saved.getCustomerId());
        
        return response;
    }

    public Customer getCustomer(Long customerId) {
        return repository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public void updateCustomer(Long customerId, CustomerRequestDTO dto) {
        Customer customer = getCustomer(customerId);
        customer.setName(dto.getName());
        customer.setDob(dto.getDob());
        customer.setContactInfo(dto.getContactInfo());
        repository.save(customer);
    }

   

    public void deleteCustomer(Long customerId) {
        if (!repository.existsById(customerId)) {
            throw new RuntimeException("Customer not found");
        }
        repository.deleteById(customerId);
    }
}