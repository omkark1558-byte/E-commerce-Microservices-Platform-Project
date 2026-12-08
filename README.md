# E-commerce Microservices Platform 
<div align="center">

  <!-- PROJECT BANNER -->
  <img src="./assets/banner.jpg" alt="SHOPLUXE - E-Commerce Microservices Platform" width="100%" />

  <br /><br />

  <h1>🛍️ SHOPLUXE — E-Commerce Microservices Platform</h1>

  <p>
    <strong>A production-style, full-stack e-commerce platform built on a distributed <em>microservices architecture</em> —<br />
    Spring Boot · Spring Cloud · API Gateway · JWT Security · Angular · MySQL · Docker.</strong>
  </p>

  <!-- TECH STACK BADGES -->
  <p>
    <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17" />
    <img src="https://img.shields.io/badge/Spring_Boot-3.2_|_4.1-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
    <img src="https://img.shields.io/badge/Spring_Cloud-Gateway_·_Eureka_·_Config-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Cloud" />
    <img src="https://img.shields.io/badge/Spring_Security-JWT_·_BCrypt-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white" alt="Spring Security" />
  </p>
  <p>
    <img src="https://img.shields.io/badge/Angular-21-DD0031?style=for-the-badge&logo=angular&logoColor=white" alt="Angular" />
    <img src="https://img.shields.io/badge/TypeScript-5-3178C6?style=for-the-badge&logo=typescript&logoColor=white" alt="TypeScript" />
    <img src="https://img.shields.io/badge/Bootstrap-5-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white" alt="Bootstrap 5" />
    <img src="https://img.shields.io/badge/MySQL-8-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
    <img src="https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker" />
    <img src="https://img.shields.io/badge/JWT-Stateless_Auth-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white" alt="JWT" />
  </p>
  <p>
    <img src="https://img.shields.io/badge/status-active_development-brightgreen?style=flat-square" alt="Status" />
    <img src="https://img.shields.io/badge/architecture-microservices-blue?style=flat-square" alt="Architecture" />
    <img src="https://img.shields.io/badge/PRs-welcome-orange?style=flat-square" alt="PRs welcome" />
  </p>

</div>

---

## Table of Contents

- [Overview](#overview)
- [UI Preview](#ui-preview)
- [Key Features](#key-features)
- [System Architecture](#system-architecture)
- [Authentication Flow](#authentication-flow)
- [Tech Stack](#tech-stack)
- [Services and Ports](#services-and-ports)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [API Reference](#api-reference)
- [Security Design](#security-design)
- [Project Structure](#project-structure)
- [Troubleshooting](#troubleshooting)
- [Roadmap](#roadmap)
- [Author](#author)
- [License](#license)

---

## Overview

**SHOPLUXE** is a distributed, microservices-based e-commerce platform designed for **scalability**, **independent service deployment** and **secure user transactions**. Each business domain — authentication, product catalog and order management — runs as its own Spring Boot service with its own database, and all traffic enters through a single **API Gateway** that handles routing and **JWT validation**. Services find each other through **Netflix Eureka service discovery** and load their settings from a **centralized Spring Cloud Config Server**.

The storefront is a modern **Angular** single-page application with a product catalog synchronized live from an external product API, a reactive shopping cart and a complete **register / login** experience.

### Why this project stands out

| Highlight | What it demonstrates |
|---|---|
| **Microservices architecture** | Domain-driven service split, database-per-service, independent build and deploy |
| **API Gateway pattern** | Single entry point, centralized routing, CORS and cross-cutting security |
| **Stateless JWT security** | Spring Security + BCrypt password hashing + HS256-signed tokens verified at the gateway |
| **Service discovery & central config** | Eureka registry and Spring Cloud Config Server |
| **Containerization** | Whole backend started with a single `docker compose up` |
| **Third-party API integration** | Real-time product catalog synchronization via RapidAPI |
| **Modern frontend** | Angular standalone components, TypeScript, Bootstrap 5, HTTP interceptors, dev-server proxy |

---

## UI Preview

<div align="center">
  <img src="./assets/home-preview.jpg" alt="SHOPLUXE storefront - home page design preview" width="720" />
  <br />
  <sub><em>SHOPLUXE storefront — home page design preview</em></sub>
</div>

---

## Key Features

### Customer experience
- 🛒 **Product catalog** with server-side **pagination**, **category filtering** and search
- 🔄 **Live product synchronization** from an external API (RapidAPI) into MySQL
- 🔎 **Product details modal** with images, description, price and stock status
- 🧺 **Reactive shopping cart** — quantity management, live total, cart badge counter and slide-out drawer
- 🔐 **Register / Login** with a dedicated authentication page, and a **login-gated checkout**
- 📱 Responsive UI built with **Angular** and **Bootstrap 5**

### Platform and security
- 🚪 **API Gateway** (Spring Cloud Gateway) — routing, CORS and a custom **JWT authentication filter**
- 🔑 **Auth Service** — user registration, login and token issuing with **BCrypt-hashed passwords**
- 🧭 **Service discovery** with Netflix Eureka and **centralized configuration** with Spring Cloud Config
- 🛡️ Public/secured route policy: product browsing is public, write operations require a valid token
- 🐳 **Docker Compose** orchestration for the full backend

---

## System Architecture

```mermaid
flowchart TB
    UI["🖥️ Angular Frontend<br/>TypeScript · Bootstrap 5<br/>:4200"]

    subgraph Edge["Edge"]
        GW["🚪 API Gateway :8080<br/>Routing · CORS · JWT filter"]
    end

    subgraph Services["Business Services"]
        AUTH["🔐 Auth Service :8083<br/>Users · Login · JWT"]
        PROD["📦 Product Service :8081<br/>Catalog · RapidAPI sync"]
        ORD["🧾 Order Service :8082<br/>Orders"]
    end

    subgraph Infra["Platform Services"]
        EUR["🧭 Eureka Server :8761<br/>Service Discovery"]
        CFG["⚙️ Config Server :8888<br/>Centralized Config"]
    end

    DB1[("MySQL<br/>shopluxe_auth")]
    DB2[("MySQL<br/>product database")]
    DB3[("MySQL<br/>order database")]

    UI -->|"HTTP / REST (/api)"| GW
    GW --> AUTH
    GW --> PROD
    GW --> ORD
    AUTH --- DB1
    PROD --- DB2
    ORD --- DB3
    GW -.->|"register and discover"| EUR
    AUTH -.-> EUR
    PROD -.-> EUR
    ORD -.-> EUR
    PROD -.->|fetch config| CFG
    ORD -.->|fetch config| CFG
```

---

## Authentication Flow

```mermaid
sequenceDiagram
    autonumber
    participant U as Angular App
    participant G as API Gateway
    participant A as Auth Service
    participant D as MySQL
    participant O as Order Service

    U->>G: POST /api/auth/register  (fullName, username, password)
    G->>A: forward (public route)
    A->>D: save user (BCrypt hash)
    A-->>U: 201 { token, fullName, username }

    U->>G: POST /api/auth/login  (username, password)
    G->>A: forward (public route)
    A->>D: find user by username
    D-->>A: user + password hash
    A->>A: BCrypt.matches(password, hash)
    A-->>U: 200 { token (JWT), fullName, username }

    U->>G: GET /api/orders  (Authorization: Bearer JWT)
    G->>G: verify signature and expiry
    G->>O: forward + X-User-* headers
    O-->>U: 200 response
```

---

## Tech Stack

| Layer | Technologies |
|---|---|
| **Backend** | Java 17, Spring Boot, Spring MVC, Spring Data JPA, Hibernate, RESTful APIs |
| **Microservices** | Spring Cloud Gateway, Netflix Eureka, Spring Cloud Config, Spring Cloud LoadBalancer |
| **Security** | Spring Security, JWT (jjwt 0.12), BCrypt, stateless sessions, CORS |
| **Frontend** | Angular (standalone components), TypeScript, RxJS, Bootstrap 5, HTTP interceptors |
| **Database** | MySQL 8 (database per service) |
| **DevOps** | Docker, Docker Compose, Maven Wrapper |
| **Observability** | Spring Boot Actuator, Micrometer Tracing (trace IDs in logs) |
| **External API** | RapidAPI product catalog |

---

## Services and Ports

| Service | Module | Port | Responsibility |
|---|---|---|---|
| Eureka Server | `ecommerce-eureka-server` | `8761` | Service registry and discovery |
| Config Server | `ecommerce-config-server` | `8888` | Centralized configuration |
| API Gateway | `ecommerce-api-gateway` | `8080` | Single entry point, routing, JWT verification |
| Auth Service | `ecommerce-auth-service` | `8083` | Registration, login, JWT issuing |
| Product Service | `ecommerce-product-service` | `8081` | Catalog, pagination, filtering, API sync |
| Order Service | `ecommerce-order-service` | `8082` | Order management |
| Frontend | `ecommerce-frontend` | `4200` | Angular storefront (dev server) |

---

## Getting Started

### Prerequisites

- **JDK 17**
- **Node.js 20.19+** (or 22+) and npm
- **Docker Desktop** (with Docker Compose v2)
- **MySQL 8** running on your machine (the containers connect through `host.docker.internal`)

### 1. Clone the repository

```bash
git clone https://github.com/omkark1558-byte/<your-repo-name>.git
cd <your-repo-name>
```

### 2. Prepare MySQL

Make sure MySQL is running and the user from your configuration is allowed to connect from Docker containers (for example `'root'@'%'` in a local development setup). The auth database is created automatically on first start; if you prefer to create it yourself:

```sql
CREATE DATABASE IF NOT EXISTS shopluxe_auth;
```

### 3. Generate a JWT secret

The **same** Base64 secret (32 bytes or more) must be used by the **Auth Service** and the **API Gateway**.

```bash
openssl rand -base64 32
```

Set it as the `APP_JWT_SECRET` environment variable for both services in `docker-compose.yml` (see [Configuration](#configuration)). **Never commit real secrets to Git.**

### 4. Build the service JARs

```bash
# Linux / macOS
for s in ecommerce-eureka-server ecommerce-config-server ecommerce-auth-service \
         ecommerce-api-gateway ecommerce-product-service ecommerce-order-service; do
  (cd "$s" && ./mvnw clean package -DskipTests)
done
```

```bat
:: Windows (CMD) - run inside each service folder
mvnw.cmd clean package -DskipTests
```

### 5. Start the backend with Docker Compose

```bash
docker compose up -d --build
```

Wait about one to two minutes for every service to register, then open the Eureka dashboard at **http://localhost:8761** — you should see `API-GATEWAY`, `AUTH-SERVICE`, `PRODUCT-SERVICE` and `ORDER-SERVICE`.

### 6. Start the Angular frontend

```bash
cd ecommerce-frontend
npm install
npm start
```

Open **http://localhost:4200**. The dev-server proxy (`proxy.conf.json`) forwards `/api/auth` to the Auth Service and all other `/api` calls to the API Gateway.

### 7. Try it out

1. Click **Sign up** and create an account (username or email, password of at least 8 characters).
2. Log out and **Log in** with the same credentials.
3. Add products to the cart and press **Proceed to Checkout** — unauthenticated users are redirected to the login page first.

---

## Configuration

| Variable | Used by | Description |
|---|---|---|
| `APP_JWT_SECRET` | Auth Service, API Gateway | Base64 secret (≥ 32 bytes) used to sign and verify JWTs — **must be identical** |
| `SPRING_DATASOURCE_URL` | Auth Service | JDBC URL, e.g. `jdbc:mysql://host.docker.internal:3306/shopluxe_auth?createDatabaseIfNotExist=true` |
| `SPRING_DATASOURCE_USERNAME` / `SPRING_DATASOURCE_PASSWORD` | Auth Service | Database credentials |
| `EUREKA_CLIENT_SERVICEURL_DEFAULTZONE` | All services | Eureka URL, e.g. `http://eureka-server:8761/eureka/` |
| `SERVER_PORT` | Any service | Overrides the port defined in `application.properties` |

Example excerpt from `docker-compose.yml`:

```yaml
auth-service:
  build: ./ecommerce-auth-service
  ports: ["8083:8083"]
  extra_hosts: ["host.docker.internal:host-gateway"]
  environment:
    - SERVER_PORT=8083
    - SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/shopluxe_auth?createDatabaseIfNotExist=true
    - SPRING_DATASOURCE_USERNAME=${DB_USER}
    - SPRING_DATASOURCE_PASSWORD=${DB_PASSWORD}
    - EUREKA_CLIENT_SERVICEURL_DEFAULTZONE=http://eureka-server:8761/eureka/
    - APP_JWT_SECRET=${JWT_SECRET}
```

> 💡 Keep `DB_USER`, `DB_PASSWORD` and `JWT_SECRET` in a local `.env` file (already ignored by Git) instead of hard-coding them. Product-catalog API credentials (RapidAPI) are read by the Product Service through the Config Server and must also stay out of version control.

---

## API Reference

All requests go through the gateway: `http://localhost:8080`

### Authentication

| Method | Endpoint | Access | Description |
|---|---|---|---|
| `POST` | `/api/auth/register` | Public | Create an account — returns a JWT |
| `POST` | `/api/auth/login` | Public | Authenticate — returns a JWT |
| `GET` | `/api/auth/me` | 🔒 Bearer token | Returns the authenticated user |

**Register**

```http
POST /api/auth/register
Content-Type: application/json

{
  "fullName": "Aditya Sharma",
  "username": "Aditya1234",
  "password": "Aditya@123"
}
```

**Response `201 Created`**

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "fullName": "Aditya Sharma",
  "username": "Aditya1234"
}
```

| Status | Meaning |
|---|---|
| `201` / `200` | Success |
| `400` | Validation failed (username 4–50 chars, password at least 8 chars) |
| `401` | Invalid credentials (login) |
| `409` | Username already taken (register) |

### Products

| Method | Endpoint | Access | Description |
|---|---|---|---|
| `GET` | `/api/products?page=0&size=8&category=electronics` | Public | Paginated catalog with optional category / search filters |
| `POST` | `/api/products/sync-amazon?category=electronics` | 🔒 Bearer token | Synchronize products from the external API |
| `POST` | `/api/products/batch` | 🔒 Bearer token | Save a batch of products |
| `PUT` | `/api/products/reduce-stock?productId=1&quantity=2` | 🔒 Bearer token | Reduce stock after a purchase |

### Orders

| Method | Endpoint | Access | Description |
|---|---|---|---|
| `*` | `/api/orders/**` | 🔒 Bearer token | Order management (checkout integration in progress) |

Send the token on protected requests:

```http
Authorization: Bearer <JWT>
```

---

## Security Design

- **Password storage** — passwords are hashed with **BCrypt**; plain-text passwords are never stored or logged.
- **Stateless authentication** — the Auth Service issues an **HS256-signed JWT** (subject and role claims, configurable expiry); no server-side sessions.
- **Gateway enforcement** — a custom `AuthenticationFilter` + `RouteValidator` verify the token signature and expiry for every protected route before a request reaches a downstream service.
- **Identity propagation** — after validation the gateway injects `X-User-Email` / `X-User-Role` headers and **strips any client-supplied copies** to prevent header spoofing.
- **Public vs protected routes** — registration, login and product browsing are public; modifying operations and orders require a valid token.
- **Hardened Auth Service** — CSRF disabled for the stateless API, `STATELESS` session policy, and Bean Validation on all request inputs.
- **CORS** — restricted to the frontend origin on the gateway.
- **Secrets management** — secrets are injected through environment variables, not committed to the repository.

---

## Project Structure

```text
.
├── docker-compose.yml
├── ecommerce-eureka-server/        # Service discovery (Netflix Eureka)
├── ecommerce-config-server/        # Centralized configuration (Spring Cloud Config)
├── ecommerce-api-gateway/          # Spring Cloud Gateway + JWT filter
│   └── src/main/java/.../security/ # AuthenticationFilter, RouteValidator, JwtUtil
├── ecommerce-auth-service/         # Registration, login, JWT issuing
│   └── src/main/java/.../          # controller · service · repository · entity · dto · security · config
├── ecommerce-product-service/      # Product catalog + external API sync
├── ecommerce-order-service/        # Order management
├── ecommerce-frontend/             # Angular storefront
│   ├── proxy.conf.json             # Dev-server proxy to the backend
│   └── src/app/
│       ├── components/             # home · login (login / sign-up page)
│       └── services/               # auth.service · auth.interceptor · product
└── assets/                         # README images
```

---

## Troubleshooting

| Symptom | Likely cause and fix |
|---|---|
| `503 Service Unavailable` on `/api/products` | The Product Service has not registered with Eureka yet — wait 30–60 s and check `http://localhost:8761` |
| `ECONNREFUSED` in the `ng serve` terminal | API Gateway or Auth Service is not running — check `docker ps` and the container logs |
| Every request returns `401` after logging in | `APP_JWT_SECRET` differs between Auth Service and API Gateway |
| `Illegal base64 character` / `WeakKeyException` at startup | The JWT secret is not valid Base64 or shorter than 32 bytes — regenerate with `openssl rand -base64 32` |
| Auth Service fails with *Unable to determine Dialect* | The container cannot reach MySQL — use `host.docker.internal`, make sure MySQL is running and the user may connect from Docker |
| Gateway returns `503` for `/api/auth/**` | `spring.application.name` of the auth service must be `auth-service` (matches the gateway route `lb://auth-service`) |

---

## Roadmap

- [x] Microservices foundation — Eureka, Config Server, API Gateway
- [x] Product catalog with pagination, category filter and search
- [x] Real-time product synchronization via RapidAPI
- [x] JWT authentication — registration and login with BCrypt
- [x] Gateway-level JWT verification and route protection
- [x] Angular storefront — cart drawer, product details modal, login / sign-up page
- [x] Dockerized backend with Docker Compose
- [ ] **Checkout and order placement** (Order Service integration) — *in progress*
- [ ] Persist the shopping cart in the database
- [ ] Order history page
- [ ] Role-based access control (admin-only product sync and management)
- [ ] Payment gateway integration (Razorpay)
- [ ] Refresh tokens and httpOnly cookie storage
- [ ] Rate limiting, password reset and OAuth (Google) sign-in
- [ ] Automated tests (JUnit 5, Mockito) and CI/CD with GitHub Actions
- [ ] Dockerize the frontend (Nginx)

---

## Author

**Omkar Kale** — Java Full-Stack Developer

[![LinkedIn](https://img.shields.io/badge/LinkedIn-omkarkale2004-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/omkarkale2004/)
[![GitHub](https://img.shields.io/badge/GitHub-omkark1558--byte-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/omkark1558-byte)
[![Email](https://img.shields.io/badge/Email-omkark1558@gmail.com-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:omkark1558@gmail.com)

---

## License

Released under the **MIT License**. See the [`LICENSE`](./LICENSE) file for details.

<div align="center">
  <br />
  <sub>If you find this project useful, please consider giving it a ⭐ on GitHub.</sub>
</div>
