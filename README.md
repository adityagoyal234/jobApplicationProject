# Microservices Job Application Platform

A production-style Spring Boot microservices architecture implementing synchronous and asynchronous communication, fault tolerance, containerization, and Kubernetes-based orchestration.

## Tech Stack

- Language: Java
- Backend: Spring Boot, Spring Cloud
- API Gateway: Spring Cloud Gateway
- Service Discovery: Eureka
- Communication:
  - REST (synchronous)
  - Kafka (asynchronous, event-driven)
- Resilience: Resilience4j (Circuit Breaker, Retry, Fallback)
- Database: PostgreSQL
- Observability: Zipkin (Distributed Tracing)
- Containerization: Docker, Docker Compose
- Orchestration: Kubernetes (Minikube)

## Microservices Overview

- `gateway` -> Entry point for client requests in local and Docker modes
- `jobms` -> Manages job listings
- `companyms` -> Manages company data
- `reviewms` -> Handles reviews
- `serviceReg` -> Eureka Server used in non-Kubernetes mode

## Architecture

### Version 1: Spring Cloud Architecture

```text
                Client
                   |
                   v
         Spring Cloud Gateway
                   |
         +---------+---------+
         v         v         v
      jobms    companyms   reviewms
         |         |         |
         +-------> PostgreSQL <-------+

(Service discovery via Eureka)
```

### Version 2: Dockerized Architecture

```text
             Docker Network
+-----------------------------------------------+
| gateway   jobms   companyms   reviewms        |
|    |         |         |         |            |
|    +---------+---------+---------+            |
|                 PostgreSQL                    |
|                 Kafka                         |
|                 Zipkin                        |
+-----------------------------------------------+
```

- Services run as containers
- Communication happens through container networking
- Kafka enables asynchronous workflows

### Version 3: Kubernetes Architecture

```text
               Kubernetes Services
        +-----------+-----------+-----------+
        v           v           v
   company-service  job-service  review-service
        |           |           |
        v           v           v
      Pods        Pods        Pods

          PostgreSQL (StatefulSet)
                    |
            Persistent Volume
```

Key changes:

- Eureka removed
- Gateway removed
- Kubernetes Service Discovery used through DNS-based service names
- External access handled directly through Kubernetes Services
- Self-healing and scaling handled by Deployments

Note: In the current manifests, `company-service` is exposed as `LoadBalancer`, while `job-service` and `review-service` use internal service discovery.

## Configuration Profiles

The system supports multiple runtime environments via Spring profiles.

### 1. Default (Local)

File: `application.properties`

- Uses Eureka and Gateway
- Runs services locally

### 2. Docker Profile

File: `application-docker.properties`

- Uses Docker container networking
- Services communicate via container names
- Kafka, Zipkin, and PostgreSQL run in containers

### 3. Kubernetes Profile

File: `application-k8s.properties`

Removes:

- Eureka
- Gateway

Uses:

- Kubernetes Services for discovery
- Communication via `http://<service-name>:<port>`

## Communication Patterns

### Synchronous (REST)

`jobms -> companyms -> reviewms`

### Asynchronous (Kafka)

`Producer -> Kafka -> Consumer`

- Event-driven communication
- Improves decoupling and scalability

## Fault Tolerance

Implemented using Resilience4j:

- Circuit Breaker
- Retry
- Fallback methods

```text
Service Failure -> Circuit Opens -> Fallback Response
```

## Observability

- Zipkin for distributed tracing
- Tracks request flow across services

## Docker Setup

```bash
docker compose -f companyms/docker-compose.yml up --build
```

This starts:

- All microservices
- PostgreSQL
- Kafka
- Zipkin

## Kubernetes Setup

```bash
minikube start --driver=docker
kubectl apply -f K8s/
```

This includes:

- Deployments for microservices
- Services for internal and external exposure
- PostgreSQL StatefulSet
- Persistent storage
