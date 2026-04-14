package com.insurepro_backend.claims.repository;

import com.insurepro_backend.claims.entity.Settlement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettlementRepository extends JpaRepository<Settlement, Long> {
}
