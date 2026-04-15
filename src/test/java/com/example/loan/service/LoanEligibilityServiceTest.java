package com.example.loan.service;

import com.example.loan.model.EligibilityResponse;
import com.example.loan.model.LoanApplication;
import com.example.loan.repository.LoanApplicationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanEligibilityServiceTest {

    @Mock
    private LoanApplicationRepository repository;

    @InjectMocks
    private LoanEligibilityService service;

    private LoanApplication eligibleApp;
    private LoanApplication ineligibleApp;

    @BeforeEach
    void setUp() {
        eligibleApp = new LoanApplication();
        eligibleApp.setIncome(60000.0);
        eligibleApp.setCreditScore(700);
        eligibleApp.setMonthlyDebt(1000.0);
        eligibleApp.setAge(30);
        eligibleApp.setEmploymentYears(2);

        ineligibleApp = new LoanApplication();
        ineligibleApp.setIncome(40000.0);
        ineligibleApp.setCreditScore(600);
        ineligibleApp.setMonthlyDebt(2000.0);
        ineligibleApp.setAge(20);
        ineligibleApp.setEmploymentYears(0);
    }

    @Test
    void checkEligibility_eligible_returnsTrueWithMaxLoan() {
        // Act
        EligibilityResponse response = service.checkEligibility(eligibleApp);

        // Assert
        assertTrue(response.isEligible());
        assertTrue(response.getReasons().isEmpty());
        assertEquals(180000.0, response.getMaxLoanAmount(), 0.01);
        verify(repository).save(eligibleApp);
    }

    @Test
    void checkEligibility_ineligible_returnsFalseWithReasons() {
        // Act
        EligibilityResponse response = service.checkEligibility(ineligibleApp);

        // Assert
        assertFalse(response.isEligible());
        assertFalse(response.getReasons().isEmpty());
        assertEquals(0.0, response.getMaxLoanAmount(), 0.01);
        verify(repository).save(ineligibleApp);
    }
}

