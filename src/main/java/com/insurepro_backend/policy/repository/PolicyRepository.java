package com.insurepro_backend.policy.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurepro_backend.policy.entity.Policy;

public interface PolicyRepository extends JpaRepository<Policy, Long> {

    List<Policy> findByCustomerId(Long customerId);
    List<Policy> findByStatus(String status);

    // ✅ ADD THESE
    long countByStatus(String status);
}
