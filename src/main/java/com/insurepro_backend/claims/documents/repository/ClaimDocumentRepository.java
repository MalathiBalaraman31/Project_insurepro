package com.insurepro_backend.claims.documents.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurepro_backend.claims.documents.entity.ClaimDocument;

public interface ClaimDocumentRepository extends JpaRepository<ClaimDocument, Long> {

    List<ClaimDocument> findByClaimId(Long claimId);
}