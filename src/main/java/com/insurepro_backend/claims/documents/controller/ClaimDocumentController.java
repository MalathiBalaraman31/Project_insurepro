


package com.insurepro_backend.claims.documents.controller;

import java.util.List;

 import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.insurepro_backend.claims.documents.entity.ClaimDocument;
import com.insurepro_backend.claims.documents.service.ClaimDocumentService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/claims/{claimId}/documents")
@Tag(name = "claim-document-controller", description = "Claim Document Upload APIs")
public class ClaimDocumentController {

    private final ClaimDocumentService service;

    public ClaimDocumentController(ClaimDocumentService service) {
        this.service = service;
    }

    // ✅ CUSTOMER uploads claim document
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping(
        consumes = "multipart/form-data"
    )
    public String uploadDocument(
            @PathVariable Long claimId,
            @RequestParam("file") MultipartFile file) {

        service.uploadDocument(claimId, file);
        return "Document uploaded successfully";
    }

    // ✅ View documents
    @PreAuthorize("hasAnyRole('CUSTOMER','CLAIMS_ADJUSTER','ADMIN')")
    @GetMapping
    public List<ClaimDocument> getDocuments(@PathVariable Long claimId) {
        return service.getDocuments(claimId);
    }
   

// ✅ View / download uploaded document
@PreAuthorize("hasAnyRole('CUSTOMER','CLAIMS_ADJUSTER','ADMIN')")
@GetMapping("/{documentId}")
public ResponseEntity<Resource> viewDocument(
        @PathVariable Long claimId,
        @PathVariable Long documentId) {

    Resource resource = service.loadDocument(documentId);

    return ResponseEntity.ok()
            .header(
                    HttpHeaders.CONTENT_DISPOSITION,
                    "inline; filename=\"" + resource.getFilename() + "\""
            )
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(resource);
}

}