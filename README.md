# Raana Dairy
**Dairy Manufacturing and Consignment Management System**

Raana Dairy is a backend-focused business management application designed to manage dairy manufacturing, inventory, vendor distribution, consignment sales, and financial settlements.

The system aims to provide accurate stock tracking, batch traceability, vendor accountability, and transparent financial records throughout the dairy distribution process.

## Business Overview
Raana Dairy distributes dairy products to vendors through a consignment model.

- Products dispatched to vendors remain the property of Raana Dairy until sold or otherwise accounted for.
- Vendor stock is tracked independently.
- Vendors report their sales.
- Vendor payments are calculated from approved sales rather than dispatched quantities.
- Unsold, damaged, expired, and returned products are tracked separately.

## Technology Stack

Technology | Purpose

Java 21 | Backend programming

Spring Boot | Application framework

Spring Data JPA | Database persistence

Spring Security | Authentication and authorization (planned)

PostgreSQL | Relational database

Redis | Caching (planned)

Apache Kafka | Event-driven communication (planned)

Maven | Build and dependency management

Flyway | Database migrations

Swagger / OpenAPI | API documentation (planned)

Docker | Containerization (planned)

Kubernetes | Container orchestration (planned)

GitHub Actions | CI/CD automation (planned)

Postman | API testing

## Architecture
The project initially follows a **modular monolith architecture**.

Business domains are separated into modules to maintain clear responsibilities and allow potential future extraction into microservices.

Planned modules:

1. Identity and Access Management
2. Supplier and Procurement Management
3. Product and SKU Management
4. Raw Material Management
5. Manufacturing and Production
6. Inventory Management
7. Vendor Management
8. Consignment Distribution
9. Vendor Sales Management
10. Returns and Reconciliation
11. Finance and Settlements
12. Reporting and Analytics

## Core Business Rules

- Dispatching products to vendors is a stock transfer, not a sale.
- Vendor payable is generated from approved sales.
- Unsold products remain Raana Dairy inventory held by vendors.
- Returned products must be inspected before being restored to saleable inventory.
- Damaged and expired products are accounted for separately.
- Inventory transactions must preserve stock accuracy and traceability.

## Project Structure

```
src/
├── main/
│   ├── java/com/raana/dairy/
│   │   ├── common/
│   │   ├── config/
│   │   └── product/
│   └── resources/
│       ├── db/migration/
│       └── application.yml
└── test/
    └── resources/
```

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL
- Git
- Maven (Maven Wrapper is included)

### Database Setup
Create a PostgreSQL database:

```
CREATE DATABASE raana_dairy;
```
Configure the database password using the `DB_PASSWORD` environment variable.

### Run the Application
On Windows PowerShell:

```
$env:DB_PASSWORD="your-local-database-password"
.\mvnw.cmd spring-boot:run
```
The application runs locally at:

```
http://localhost:8080
```

### Run Tests

```
.\mvnw.cmd test
```

## API Development Progress

Feature | Status

Spring Boot project setup | Completed

PostgreSQL integration | Completed

Flyway migration setup | Completed

Initial database schema | Completed

Product category APIs | Completed

Product and SKU APIs | Planned

Authentication and authorization | Planned

Inventory management | Planned

Manufacturing management | Planned

Vendor and consignment management | Planned

Finance and settlements | Planned

## Development Approach
The project is being developed incrementally:

1. Establish the backend foundation.
2. Implement business modules.
3. Add validation, exception handling, and automated tests.
4. Introduce security and API documentation.
5. Integrate caching and asynchronous event processing.
6. Explore microservices and container orchestration.

## Project Status
**Active Development**

This project is being developed as a practical backend engineering portfolio project, with an emphasis on real business workflows, database design, API development, and scalable architecture.

---

*Built with Java and Spring Boot.*
