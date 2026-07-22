**# Digital Wallet API**

**Overview**

Digital Wallet API is a Spring Boot REST application that allows users to register, authenticate using JWT, manage their wallet balance, transfer money, and view transaction history. It also provides admin APIs to view all wallets and all transactions.

**Tech Stack**

* Java 17
* Spring Boot 3.x
* Spring Security
* Spring Data JPA
* MySQL
* JWT Authentication
* Maven

**Project Setup**

**Prerequisites**

* Java 17 or later
* Maven
* MySQL Server
* IDE (IntelliJ IDEA / Eclipse / VS Code)

**API Endpoints**

**Authentication**

* POST `/auth/register`
* POST `/auth/login`
* POST `/auth/admin-register`

**Wallet APIs**

* POST `/wallet/add-money`
* POST `/wallet/transfer`
* GET `/wallet`
* GET `/wallet/transactions`

**Admin APIs**

* GET `/admin/wallets`
* GET `/admin/transactions`

**Design Decisions**

* JWT is used for authentication and authorization.
* BCrypt is used for password encryption.
* Every registered user automatically receives a wallet with zero balance.
* Role-based authorization is implemented using Spring Security.
* Users can access only their own wallet APIs.
* Admin users can access wallet and transaction reports.
* Idempotency is implemented using a unique `Idempotency-Key` generated on the client side.
* Optimistic locking (`@Version`) is used on the `Wallet` entity to reduce concurrent update issues.
* DTOs are used for request and response objects to avoid exposing entity internals.
