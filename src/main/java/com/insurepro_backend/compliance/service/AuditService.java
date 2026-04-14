package com.insurepro_backend.compliance.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.insurepro_backend.compliance.entity.AuditLog;
import com.insurepro_backend.compliance.repository.AuditLogRepository;

@Service
public class AuditService {

    private final AuditLogRepository repository;

    public AuditService(AuditLogRepository repository) {
        this.repository = repository;
    }

    // ✅ Called by Policy / Claims / Payment services internally
    public void logAction(Long userId,
                          String action,
                          String module,
                          String status) {

        AuditLog log = new AuditLog();
        log.setUserId(userId);
        log.setAction(action);
        log.setModule(module);
        log.setStatus(status);
        log.setTimestamp(LocalDateTime.now());

        repository.save(log);
    }

    // ✅ Audit log review
    public List<AuditLog> getAllLogs() {
        return repository.findAll();
    }

    // ✅ Exception tracking
    public List<AuditLog> getExceptionLogs() {
        return repository.findByStatus("FAILURE");
    }
}