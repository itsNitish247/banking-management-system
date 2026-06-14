# Database Design

## Overview

The database is designed using relational modeling principles. The current version consists of three core entities:

* Customer
* Account
* Transaction

---

# Customer Table

Stores customer information.

| Column          | Type      | Description                |
| --------------- | --------- | -------------------------- |
| id              | BIGINT    | Primary Key                |
| customer_number | VARCHAR   | Unique Customer Identifier |
| first_name      | VARCHAR   | First Name                 |
| last_name       | VARCHAR   | Last Name                  |
| email           | VARCHAR   | Email Address              |
| phone           | VARCHAR   | Contact Number             |
| created_at      | TIMESTAMP | Record Creation Time       |
| updated_at      | TIMESTAMP | Last Update Time           |

---

# Account Table

Stores banking account information.

| Column         | Type    | Description              |
| -------------- | ------- | ------------------------ |
| id             | BIGINT  | Primary Key              |
| account_number | VARCHAR | Unique Account Number    |
| account_type   | VARCHAR | SAVINGS / CURRENT        |
| status         | VARCHAR | ACTIVE / FROZEN / CLOSED |
| balance        | DECIMAL | Current Balance          |
| customer_id    | BIGINT  | Customer Reference       |

---

# Transaction Table

Stores financial transactions.

| Column           | Type    | Description                   |
| ---------------- | ------- | ----------------------------- |
| id               | BIGINT  | Primary Key                   |
| reference_number | VARCHAR | Unique Transaction Reference  |
| transaction_type | VARCHAR | DEPOSIT / WITHDRAW / TRANSFER |
| status           | VARCHAR | SUCCESS / FAILED / PENDING    |
| amount           | DECIMAL | Transaction Amount            |
| remarks          | VARCHAR | Description                   |
| from_account_id  | BIGINT  | Source Account                |
| to_account_id    | BIGINT  | Destination Account           |

---

# Relationships

## Customer → Account

One customer can own multiple accounts.

```text
Customer 1 ------ N Account
```

---

## Account → Transaction

One account can participate in multiple transactions.

```text
Account 1 ------ N Transaction
```

---

# Entity Relationship Diagram

```text
Customer
   |
   | 1 : N
   |
Account
   |
   | 1 : N
   |
Transaction
```

---

# Design Decisions

## BigDecimal for Monetary Values

Account balances and transaction amounts use BigDecimal instead of double to avoid floating-point precision issues.

## Transaction Ledger

Transaction history is stored separately from account balances.

Benefits:

* Auditability
* Traceability
* Historical Reporting
* Regulatory Compliance
