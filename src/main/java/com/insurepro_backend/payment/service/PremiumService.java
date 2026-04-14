package com.insurepro_backend.payment.service;

import org.springframework.stereotype.Service;

@Service
public class PremiumService {

    public double calculatePremium(String policyType) {
        return switch (policyType) {
            case "HEALTH" -> 5000;
            case "LIFE" -> 8000;
            case "VEHICLE" -> 3000;
            default -> 4000;
        };
    }
}