package com.example.loan.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoanApplication {
    @NotNull(message = "Income is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private Double income;

    @NotNull(message = "Credit score is required")
    @Min(value = 300)
    @Max(value = 850)
    private Integer creditScore;

    @NotNull(message = "Monthly debt is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private Double monthlyDebt;

    @NotNull(message = "Age is required")
    @Min(value = 18)
    @Max(value = 100)
    private Integer age;

    @NotNull(message = "Employment years is required")
    @Min(value = 0)
    private Integer employmentYears;
}

