package com.example.loan.controller;

import com.example.loan.model.LoanApplication;
import com.example.loan.model.EligibilityResponse;
import com.example.loan.service.LoanEligibilityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan")
public class LoanController {

    @Autowired
    private LoanEligibilityService service;

    @PostMapping("/eligible")
    public ResponseEntity<EligibilityResponse> checkEligibility(@Valid @RequestBody LoanApplication application) {
        EligibilityResponse response = service.checkEligibility(application);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/eligible")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Loan Eligibility Service is healthy");
    }
}

