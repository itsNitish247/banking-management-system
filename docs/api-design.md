# API Design

## API Overview

The system follows RESTful API principles.

Base URL:

```text
http://localhost:9090
```

---

# Customer APIs

## Create Customer

```http
POST /api/customers
```

Creates a new customer.

### Request

```json
{
  "firstName": "Nitish",
  "lastName": "Kumar",
  "email": "nitish@example.com"
}
```

---

## Get All Customers

```http
GET /api/customers
```

Returns all registered customers.

---

# Account APIs

## Create Account

```http
POST /api/accounts
```

Creates a bank account for an existing customer.

### Request

```json
{
  "customerId": 1,
  "accountType": "SAVINGS",
  "initialDeposit": 5000
}
```

---

# Transaction APIs

## Deposit

```http
POST /api/transactions/deposit
```

### Request

```json
{
  "accountNumber": "100000000001",
  "amount": 5000
}
```

---

## Withdraw

```http
POST /api/transactions/withdraw
```

### Request

```json
{
  "accountNumber": "100000000001",
  "amount": 1000
}
```

---

## Transfer

```http
POST /api/transactions/transfer
```

### Request

```json
{
  "fromAccountNumber": "100000000001",
  "toAccountNumber": "100000000002",
  "amount": 500
}
```

---

# Error Handling

All APIs return a standardized error response.

```json
{
  "timestamp": "2026-06-14T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Account not found"
}
```

---

# API Documentation

Swagger UI:

```text
http://localhost:9090/swagger-ui/index.html
```

OpenAPI documentation is automatically generated using SpringDoc OpenAPI.
