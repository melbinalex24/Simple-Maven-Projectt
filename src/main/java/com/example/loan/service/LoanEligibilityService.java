package com.example.loan.service;

import com.example.loan.model.LoanApplication;
import com.example.loan.model.EligibilityResponse;
import com.example.loan.repository.LoanApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoanEligibilityService {

    @Autowired
    private LoanApplicationRepository repository;

    public EligibilityResponse checkEligibility(LoanApplication application) {
        repository.save(application); // Persist for record

        List<String> reasons = new ArrayList<>();
        boolean eligible = true;

        // Criteria
        double debtToIncome = application.getMonthlyDebt() / application.getIncome();

        if (application.getIncome() < 50000) {
            eligible = false;
            reasons.add("Income below $50,000 threshold");
        }
        if (application.getCreditScore() < 650) {
            eligible = false;
            reasons.add("Credit score below 650");
        }
        if (debtToIncome >= 0.4) {
            eligible = false;
            reasons.add("Debt-to-income ratio >= 40%");
        }
        if (application.getAge() < 21 || application.getAge() > 65) {
            eligible = false;
            reasons.add("Age not between 21-65");
        }
        if (application.getEmploymentYears() < 1) {
            eligible = false;
            reasons.add("Less than 1 year employment");
        }

        double maxLoan = eligible ? application.getIncome() * 3 : 0; // Simple rule

        EligibilityResponse response = new EligibilityResponse();
        response.setEligible(eligible);
        response.setReasons(reasons);
        response.setMaxLoanAmount(maxLoan);

        return response;
    }
}

