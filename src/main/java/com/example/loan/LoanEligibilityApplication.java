package com.example.loan;

import com.example.loan.model.LoanApplication;
import com.example.loan.repository.LoanApplicationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.loan")
@EntityScan(basePackages = "com.example.loan.model")
@EnableJpaRepositories(basePackages = "com.example.loan.repository")
public class LoanEligibilityApplication implements CommandLineRunner {

    private final LoanApplicationRepository repository;

    public LoanEligibilityApplication(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    public static void main(String[] args) {
        SpringApplication.run(LoanEligibilityApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Sample data for testing
        LoanApplication sample1 = new LoanApplication();
        sample1.setIncome(60000.0);
        sample1.setCreditScore(700);
        sample1.setMonthlyDebt(1000.0);
        sample1.setAge(30);
        sample1.setEmploymentYears(2);
        repository.save(sample1);

        LoanApplication sample2 = new LoanApplication();
        sample2.setIncome(40000.0);
        sample2.setCreditScore(600);
        sample2.setMonthlyDebt(2000.0);
        sample2.setAge(20);
        sample2.setEmploymentYears(0);
        repository.save(sample2);

        System.out.println("Sample loan applications loaded for testing.");
    }
}

