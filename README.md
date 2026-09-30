# 🏦 Bank Account API

A Spring Boot REST API for opening and managing **Savings**, **Current** and **Fixed Deposit** accounts.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=springboot&logoColor=white)

## Highlights
- **Factory pattern** (`AccountServiceFactory`) picks the right service for each account type
- **FD calculator** with tenure-based interest rates, set in config
- **Uniform API responses**: every endpoint returns a `ResponseWrapperDto` with metadata, and errors go through a `GlobalControllerAdvice` with error codes
- Inheritance-based model: `Account` → `SavingsAccount` / `CurrentAccount` / `FixedDepositAccount`

## API — `/accounts`
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/` | Open an account |
| `GET` | `/{id}` | Get account details |
| `GET` | `/customer/{customerId}` | All accounts for a customer |
| `POST` | `/{id}/deposit` | Deposit money |
| `POST` | `/{id}/withdraw` | Withdraw money |
| `GET` | `/{id}/interest` | Calculate interest |

## Run locally
```bash
./mvnw spring-boot:run
```
