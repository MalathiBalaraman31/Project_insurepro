package com.insurepro_backend.claims.documents.service;



import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.insurepro_backend.claims.documents.entity.ClaimDocument;
import com.insurepro_backend.claims.documents.repository.ClaimDocumentRepository;

@Service
public class ClaimDocumentService {

    private final ClaimDocumentRepository repository;

    private static final String UPLOAD_DIR = "uploads/claims/";

    public ClaimDocumentService(ClaimDocumentRepository repository) {
        this.repository = repository;
    }

    public void uploadDocument(Long claimId, MultipartFile file) {

        try {
            File dir = new File(UPLOAD_DIR + claimId);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String filePath = dir.getAbsolutePath() + "/" + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            ClaimDocument doc = new ClaimDocument();
            doc.setClaimId(claimId);
            doc.setFileName(file.getOriginalFilename());
            doc.setFileType(file.getContentType());
            doc.setFilePath(filePath);
            doc.setUploadedDate(LocalDateTime.now());

            repository.save(doc);

        } catch (Exception e) {
            throw new RuntimeException("File upload failed");
        }
    }

    public List<ClaimDocument> getDocuments(Long claimId) {
        return repository.findByClaimId(claimId);
    }

    // ✅ Load document to view/download
public Resource loadDocument(Long documentId) {

    ClaimDocument document = repository.findById(documentId)
            .orElseThrow(() -> new RuntimeException("Document not found"));

    try {
        Path path = Paths.get(document.getFilePath());
        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists()) {
            throw new RuntimeException("File not found");
        }

        return resource;

    } catch (Exception e) {
        throw new RuntimeException("Could not load document");
    }
}
}