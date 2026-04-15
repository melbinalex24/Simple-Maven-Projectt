# Simple-Maven-Projectt with Loan Eligibility System

Spring Boot microservice for accurate bank loan eligibility decisions. Full CI/CD ready.

## Loan Eligibility System
Standalone subproject: `./loan-eligibility-system/`

## Run Locally
```bash
cd loan-eligibility-system
mvn spring-boot:run
```
- H2: http://localhost:8080/h2-console
- API Test:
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
cd loan-eligibility-system
docker build -t melbinalex24/loan-eligibility-system .
docker run -p 8080:8080 melbinalex24/loan-eligibility-system
```

## Jenkins Pipeline
localhost:8080 - SCM Git repo/branch blackboxai/loan-eligibility-system, Script Path: Jenkinsfile

## Kubernetes
```bash
kubectl apply -f loan-eligibility-system/k8s-deployment.yaml
```

## Tests
```bash
cd loan-eligibility-system && mvn test
```

Merge PR for integration!
