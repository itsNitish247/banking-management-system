# Banking Management System

A Spring Boot based banking application that simulates core banking operations such as customer onboarding, account management, deposits, withdrawals, and fund transfers.

## Features

* Customer Management
* Account Creation
* Deposit Funds
* Withdraw Funds
* Transfer Funds
* Transaction Tracking
* Global Exception Handling
* Swagger API Documentation

## Tech Stack

* Java 17
* Spring Boot 3.5.14
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Swagger/OpenAPI

## Getting Started

### Clone Repository

```bash
git clone https://github.com/itsNitish247/banking-management-system.git
```

### Create Database

```sql
CREATE DATABASE banking_db;
```

### Run Application

```bash
mvn spring-boot:run
```

Swagger UI:

```text
http://localhost:9090/swagger-ui/index.html
```

## Documentation

* Architecture Design → docs/architecture.md
* Database Design → docs/database-design.md
* API Design → docs/api-design.md
* Future Enhancements → docs/future-enhancements.md

## Current Status

Implemented:

* Customer Module
* Account Module
* Deposit
* Withdraw
* Transfer
* Transaction Tracking

Planned:

* JWT Authentication
* Role Based Access Control
* Docker Support
* Transaction History APIs
