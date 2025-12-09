# Banking System Simulator (Phase 2 - Microservices)

## Overview
This is the **Microservices** implementation of the Banking System. It refactors the Phase 1 Monolith into a distributed architecture using **Spring Boot** and **Spring Cloud**.

## Architecture
The system is split into independent microservices:
1.  **Eureka Server (Port 8761):** Service Discovery / Registry.
2.  **API Gateway (Port 8080):** Central entry point that routes requests.
3.  **Account Service (Port 8081):** Manages account data (MongoDB: `accounts_db`).
4.  **Transaction Service (Port 8082):** Handles deposits/transfers (MongoDB: `transactions_db`).

## Tech Stack
* **Java 17/21**
* **Spring Boot 3.x**
* **Spring Cloud Gateway (Reactive/Netty)**
* **Netflix Eureka**
* **OpenFeign** (Inter-service communication)
* **MongoDB**

## Setup & Run Instructions
**Important:** Please start the services in this exact order:

1.  **Start Eureka Server**
    * Run `EurekaServerApplication.java`
    * Verify at `http://localhost:8761`
2.  **Start Account Service**
    * Run `AccountServiceApplication.java`
3.  **Start Transaction Service**
    * Run `TransactionServiceApplication.java`
4.  **Start API Gateway**
    * Run `ApiGatewayApplication.java`

## API Endpoints (via Gateway)
* **Create Account:** `POST http://localhost:8080/api/accounts`
* **Deposit:** `POST http://localhost:8080/api/transactions/deposit`
* **Transfer:** `POST http://localhost:8080/api/transactions/transfer`
* **Check Balance:** `GET http://localhost:8080/api/accounts/{id}`