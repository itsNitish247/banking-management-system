# System Architecture

## Overview

The Banking Management System is a REST-based backend application developed using Spring Boot. The application follows a layered architecture pattern to ensure separation of concerns, maintainability, testability, and scalability.

The system currently supports customer onboarding, account management, deposits, withdrawals, and fund transfers.

---

# Architecture Diagram

```text
Client / Swagger UI
          |
          v
+--------------------+
|   Controller Layer |
+--------------------+
          |
          v
+--------------------+
|    Service Layer   |
+--------------------+
          |
          v
+--------------------+
| Repository Layer   |
+--------------------+
          |
          v
+--------------------+
|      MySQL DB      |
+--------------------+
```

---

# Layer Responsibilities

## Controller Layer

The controller layer exposes REST endpoints and acts as the entry point into the system.

Responsibilities:

* Handle HTTP requests
* Validate request payloads
* Delegate business logic to services
* Return API responses

Current Controllers:

* CustomerController
* AccountController
* TransactionController

---

## Service Layer

Contains the business logic of the application.

Responsibilities:

* Customer creation
* Account creation
* Balance management
* Transaction processing
* Business rule validation

Examples:

* Prevent withdrawal when balance is insufficient
* Validate transfer requests
* Generate account numbers
* Generate transaction references

Transaction-sensitive operations are executed using:

```java
@Transactional
```

to guarantee data consistency.

---

## Repository Layer

Uses Spring Data JPA repositories for database interaction.

Responsibilities:

* CRUD operations
* Query execution
* Entity persistence

Repositories:

* CustomerRepository
* AccountRepository
* TransactionRepository

---

## Database Layer

The database stores:

* Customer Information
* Account Information
* Transaction History

MySQL is used as the relational database.

---

# Request Flow Example

## Fund Transfer

1. Client initiates transfer request.
2. Controller receives request.
3. Service validates source and destination accounts.
4. Service validates available balance.
5. Amount is debited from source account.
6. Amount is credited to destination account.
7. Transaction record is created.
8. Changes are committed as a single database transaction.

If any step fails, all changes are rolled back.
