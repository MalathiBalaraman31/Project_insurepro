package com.insurepro_backend.claims.documents.entity;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Entity
@Getter
@Setter
public class ClaimDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;

    @Column(nullable = false)
    private Long claimId;

    private String fileName;

    private String fileType;

    private String filePath;

    private LocalDateTime uploadedDate;
}