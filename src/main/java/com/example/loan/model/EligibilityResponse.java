package com.example.loan.model;

import java.util.List;

import lombok.Data;

@Data
public class EligibilityResponse {
    private boolean eligible;
    private List<String> reasons;
    private double maxLoanAmount; // Suggested max based on income/debt
}

