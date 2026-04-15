# Loan Eligibility System

Spring Boot application for accurate loan eligibility decisions.

## Run Locally
```bash
cd loan-eligibility-system
mvn spring-boot:run
```

H2 console: http://localhost:8080/h2-console

## Test API
```bash
curl -X POST http://localhost:8080/api/loan/eligible \
  -H "Content-Type: application/json" \
  -d '{
    "income": 60000,
    "creditScore": 700,
    "monthlyDebt": 1000,
    "age": 30,
    "employmentYears": 2
  }'
```

## Docker
```bash
docker build -t loan-eligibility .
docker run -p 8080:8080 loan-eligibility
```

## Deploy
- Jenkins: Run pipeline
- K8s: kubectl apply -f k8s-deployment.yaml

## Tests
mvn test
