# Company Owner REST API

## Overview

This project is a Spring Boot REST API for managing Companies and their Owners.

A Company contains:

* CVR
* Phone Number
* Address
* Profitability
* One or more Owners

An Owner contains:

* Name
* CPR
* Address

The profitability value is obtained through an external service abstraction (`ProfitabilityProvider`). For the purpose of this assignment, the external service is mocked.

---

## Technology Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* H2 Database (Integration Tests)
* Maven
* ModelMapper
* JUnit 5
* Mockito

---

## Architecture

The application follows a layered architecture:

```
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

### Layers

**Controller**

* Handles HTTP requests and responses.

**Service**

* Contains business logic.
* Coordinates persistence and external profitability lookup.

**Repository**

* Uses Spring Data JPA for database access.

**Adapter**

* Encapsulates external profitability service integration.
* Makes the implementation replaceable without impacting business logic.

---

## Domain Model

### Company

| Field         | Type       |
| ------------- | ---------- |
| companyId     | Long       |
| cvr           | String     |
| phoneNumber   | String     |
| profitability | BigDecimal |
| address       | Address    |
| owners        | Set<Owner> |

### Owner

| Field   | Type    |
| ------- | ------- |
| ownerId | Long    |
| name    | String  |
| cpr     | String  |
| address | Address |

### Relationship

```
Company 1 ---- * Owner
```

A company can have multiple owners.

---

## API Endpoints

### Create Company

```
POST /api/v1/companies
```

### Get Company By Id

```
GET /api/v1/companies/{companyId}
```

### Update Company

```
PUT /api/v1/companies/{companyId}
```

### Delete Company

```
DELETE /api/v1/companies/{companyId}
```

---

## Sample Request

```json
{
  "cvr": "12345678",
  "phoneNumber": "99999999",
  "address": {
    "city": "Copenhagen",
    "postalCode": "2300",
    "country": "Denmark"
  },
  "owners": [
    {
      "name": "John Doe",
      "cpr": "123456-7890",
      "address": {
        "city": "Odense",
        "postalCode": "5000",
        "country": "Denmark"
      }
    }
  ]
}
```

---

## Running the Application

### Prerequisites

* Java 17+
* Maven
* MySQL

### Database

Create a database:

```sql
CREATE DATABASE companyowner_application;
```

Update credentials in:

```properties
application.properties
```

### Start Application

```bash
mvn clean install
mvn spring-boot:run
```

Application starts on:

```
http://localhost:9091
```

---

## Running Tests

Execute:

```bash
mvn test
```

Integration tests run against an in-memory H2 database.

---
