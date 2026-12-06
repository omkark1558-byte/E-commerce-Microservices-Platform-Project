# E-commerce Microservices Platform 
<div align="center">

  <!-- PROJECT BANNER IMAGE -->
  <img src="./assets/banner.png" alt="SHOPLUXE E-commerce Microservices Banner" width="100%" />

  <br />

  <h1>🛍️ SHOPLUXE — E-Commerce Microservices Platform</h1>

  <p>
    <strong>A scalable, enterprise-grade full-stack e-commerce architecture built with Spring Boot, Spring Cloud, Angular, JWT Security, and Docker.</strong>
  </p>

  <!-- TECH STACK BADGES -->
  <p>
    <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17" />
    <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
    <img src="https://img.shields.io/badge/Spring_Cloud-Microservices-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Cloud" />
    <img src="https://img.shields.io/badge/Angular-Frontend-DD0031?style=for-the-badge&logo=angular&logoColor=white" alt="Angular" />
    <img src="https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
    <img src="https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker" />
  </p>

</div>

---

## 📖 Overview

**SHOPLUXE** is a distributed microservices-based e-commerce platform designed to handle high scalability, independent service deployment, and secure user transactions. It decouples core business domains—such as authentication, product catalog, and order processing—behind a unified **API Gateway** with centralized configuration and service discovery.

---

## 🏗️ System Architecture

```text
                        ┌─────────────────────────┐
                        │    Angular Frontend     │
                        │  (TypeScript + BS5)     │
                        └────────────┬────────────┘
                                     │ HTTP / REST
                                     ▼
                        ┌─────────────────────────┐
                        │   API Gateway (8080)    │
                        │  (Routing & JWT Filter) │
                        └────────────┬────────────┘
                                     │
            ┌────────────────────────┼────────────────────────┐
            │                        │                        │
            ▼                        ▼                        ▼
┌───────────────────────┐ ┌───────────────────────┐ ┌───────────────────────┐
│     Auth Service      │ │    Product Service    │ │     Order Service     │
│  (JWT & User Mgmt)    │ │  (Catalog & RapidAPI) │ │  (Cart & Checkout)    │
└───────────┬───────────┘ └───────────┬───────────┘ └───────────┬───────────┘
            │                         │                         │
            └─────────────────────────┼─────────────────────────┘
                                      │
                   ┌──────────────────┴──────────────────┐
                   ▼                                     ▼
      ┌─────────────────────────┐           ┌─────────────────────────┐
      │  Eureka Discovery Server│           │   Spring Config Server  │
      └─────────────────────────┘           └─────────────────────────┘
