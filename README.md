# NeoBank X

**A cloud-native digital banking platform with RBI-inspired payment infrastructure.**

NeoBank X is a portfolio-grade, simulated banking application designed to demonstrate scalable backend engineering, secure digital payments, event-driven microservices, cloud infrastructure, AI-powered fraud detection, and big-data analytics.

> **Disclaimer:** NeoBank X is an educational project. It is not affiliated with the Reserve Bank of India (RBI) or NPCI and does not process real banking transactions.

## Project Objectives

- Design scalable, independently deployable Java microservices.
- Implement customer onboarding, accounts, simulated money transfers, and transaction history.
- Build a double-entry ledger supporting accurate financial records.
- Introduce payment idempotency, audit trails, reconciliation, and reliable event processing.
- Secure APIs using Keycloak, OAuth2/OIDC, JWT, and permission-based access.
- Develop a React and TypeScript banking dashboard.
- Implement event-driven workflows using Apache Kafka.
- Add Redis caching and rate limiting.
- Explore AI-based fraud detection and large-scale transaction analytics.
- Containerize and deploy services using Docker, Kubernetes, and AWS.

## Technology Stack

| Layer | Technologies |
|---|---|
| Backend | Java 17, Spring Boot, Spring Cloud Gateway |
| Frontend | React, TypeScript, Mantine UI |
| Security | Keycloak, OAuth2, OpenID Connect, JWT |
| Databases | PostgreSQL, MySQL |
| Caching | Redis |
| Messaging | Apache Kafka |
| Testing | JUnit, Mockito, integration testing |
| DevOps | Git, GitHub, Maven, Docker, GitHub Actions |
| Cloud | AWS, Kubernetes |
| Analytics | Python, Apache Spark, AI/ML |

## High-Level Architecture

```text
                      React + TypeScript
                              |
                              v
                     Spring Cloud Gateway
                              |
             +----------------+----------------+
             |                |                |
             v                v                v
       Customer Service  Account Service  Payment Service
             |                |                |
             +----------------+----------------+
                              |
                       Ledger Service
                              |
                         PostgreSQL

                  Kafka Event Streaming
                              |
             +----------------+----------------+
             |                                 |
             v                                 v
      Notification Service              Fraud Detection
                                               |
                                        Big Data Analytics

             Keycloak: Authentication & Authorization
             Redis: Caching and Rate Limiting
```

*Architecture represents the planned target system, not the currently deployed implementation.*

## Current Development Status

**Sprint 1 — Platform Foundation (In Progress)**

Completed:

- Created NeoBank X repository structure.
- Configured the backend Maven multi-module build.
- Created the Spring Cloud Gateway application.
- Configured Java 17.
- Started the API Gateway on port `8081`.
- Verified the Spring Boot Actuator health endpoint.
- Initialized the local Git repository.

Upcoming:

- Configure GitHub repository and initial commit.
- Implement API Gateway routing.
- Build Customer Service.
- Set up PostgreSQL, Redis, and Keycloak.
- Introduce automated testing and CI/CD.

## Local Development

**Requirements:** Windows 11, Java 17, Maven, IntelliJ IDEA, Git.

To start the API Gateway, run `ApiGatewayApplication` from IntelliJ IDEA.

Local health endpoint:

`http://localhost:8081/actuator/health`

A response containing `"status":"UP"` confirms that the application reports healthy startup.

## Development Roadmap

The project follows a 26-week plan organized into 13 two-week sprints, with weekly GitHub progress and a target AWS deployment cadence of every two weeks.

## License

License to be determined. All rights reserved until a license is explicitly added.
