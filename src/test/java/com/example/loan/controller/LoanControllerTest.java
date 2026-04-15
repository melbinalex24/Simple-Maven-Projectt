package com.example.loan.controller;

import com.example.loan.model.EligibilityResponse;
import com.example.loan.model.LoanApplication;
import com.example.loan.service.LoanEligibilityService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LoanController.class)
class LoanControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LoanEligibilityService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void checkEligibility_eligible_returns200WithResponse() throws Exception {
        LoanApplication app = new LoanApplication();
        app.setIncome(60000.0);
        app.setCreditScore(700);
        app.setMonthlyDebt(1000.0);
        app.setAge(30);
        app.setEmploymentYears(2);

        EligibilityResponse response = new EligibilityResponse();
        response.setEligible(true);
        response.setMaxLoanAmount(180000.0);
        when(service.checkEligibility(any(LoanApplication.class))).thenReturn(response);

        mockMvc.perform(post("/api/loan/eligible")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(app)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eligible").value(true))
                .andExpect(jsonPath("$.maxLoanAmount").value(180000.0));
    }
}

