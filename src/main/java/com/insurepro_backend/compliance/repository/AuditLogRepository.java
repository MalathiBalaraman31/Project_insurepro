package com.insurepro_backend.compliance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurepro_backend.compliance.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    // Used for exception tracking
    List<AuditLog> findByStatus(String status);
}