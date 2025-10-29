# Customer Rewards API

A simple **Spring Boot** REST API that calculates customer reward points based on purchases made over a 3-month period.

## Reward Rules
- 2 points per dollar spent **over $100**
- 1 point per dollar spent **between $50 and $100**
- $120 → (2×20) + (1×50) = **90 points**

## Tech Stack
- Java 17+
- Spring Boot 3
- Maven
- RESTful JSON API (no database)

## End Points
- `GET	/api/rewards	All customers with monthly + total points`
- `GET	/api/rewards/{customerId}	Single customer summary`

## Run Locally
```bash
cd rewards-api
./mvnw spring-boot:run