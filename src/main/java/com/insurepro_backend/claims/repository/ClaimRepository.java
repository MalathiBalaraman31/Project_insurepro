package com.insurepro_backend.claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurepro_backend.claims.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

    List<Claim> findByCustomerId(Long customerId);

    // ✅ ADD THIS
    long countByStatus(String status);
}