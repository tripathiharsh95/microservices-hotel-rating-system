# Hotel Rating System — Spring Boot Microservices

A scalable **Hotel Rating System** built using **Spring Boot Microservices Architecture**, demonstrating independently deployable services, service discovery, centralized configuration, and a **polyglot persistence** strategy across three different databases.

---

## Overview

This project simulates a real-world hotel rating platform split into independently deployable microservices — User, Hotel, and Rating — that communicate with each other over REST, register themselves with a service registry, and pull their configuration from a centralized config server. Each service uses the database best suited to its data model rather than a single shared database.

---

## Features

- Microservices-based architecture with independently deployable services
- User, Hotel, and Rating management
- API Gateway for centralized request routing
- Eureka Service Registry for service discovery
- Spring Cloud Config Server for centralized configuration
- Inter-service communication using both **OpenFeign** (declarative) and **RestTemplate** (imperative)
- OAuth2 authentication via **Okta**
- Spring Security integration on all endpoints
- Polyglot persistence — a different database per service
- Centralized exception handling
- Layered architecture (Controller → Service → Repository)

---

## Microservices Included

| Service | Description | Database |
|---|---|---|
| **API Gateway** | Routes incoming requests to the appropriate microservice | — |
| **Service Registry (Eureka)** | Registers and discovers all microservices | — |
| **Config Server** | Provides centralized configuration for all services | — |
| **User Service** | Manages user information and aggregates hotel ratings for a user | MySQL |
| **Hotel Service** | Manages hotel details | MongoDB |
| **Rating Service** | Stores and manages hotel ratings | PostgreSQL |

---

## Why Polyglot Persistence?

Rather than using one database for everything, each service uses the database that best fits its data shape and access pattern:

- **User Service → MySQL** — user records are structured and relational, and benefit from strong ACID guarantees for account-related data.
- **Hotel Service → MongoDB** — hotel details (amenities, images, nested location data) are naturally document-shaped and don't need a fixed relational schema.
- **Rating Service → PostgreSQL** — ratings benefit from strong consistency and richer querying/aggregation support (e.g., average rating per hotel).

This also means each service can scale, back up, and evolve its schema independently of the others.

---

## Tech Stack

**Backend:** Java 21, Spring Boot 3, Spring MVC, Spring Data JPA, Spring Security, OAuth2 (Okta)

**Spring Cloud:** Spring Cloud Gateway, Eureka Server, Config Server, OpenFeign

**Databases:** MySQL, MongoDB, PostgreSQL

**Build Tool:** Maven

**Tools:** IntelliJ IDEA, Postman, Git, GitHub

---

## Project Structure

```
microservices-hotel-rating-system
│
├── ApiGateway
├── ConfigServer
├── ServiceRegistry
├── UserService      (MySQL)
├── HotelService      (MongoDB)
└── RatingService      (PostgreSQL)
```

---

## Architecture

```
                    Client
                      │
                      ▼
                API Gateway
                      │
      ┌───────────────┼───────────────┐
      ▼               ▼               ▼
 User Service    Hotel Service    Rating Service
 (MySQL)         (MongoDB)        (PostgreSQL)
      │               │                │
      └───────┬───────┴────────────────┘
              │
       Eureka Server
              │
       Config Server
```

---

## Microservice Communication

| From → To | Method |
|---|---|
| User Service → Hotel Service | OpenFeign (declarative client) |
| User Service → Rating Service | RestTemplate (imperative client) |

Using both approaches in the same project was intentional — it demonstrates the trade-offs between declarative (Feign) and imperative (RestTemplate) inter-service communication styles.

---

## Security

- OAuth2 authentication
- Okta as the Identity Provider
- Spring Security on all endpoints
- Token-based authorization across the API Gateway and downstream services

---

## REST APIs

**User Service**
- `POST /users` — Create user
- `GET /users/{id}` — Get user by ID (includes aggregated hotel ratings)
- `GET /users` — Get all users

**Hotel Service**
- `POST /hotels` — Create hotel
- `GET /hotels/{id}` — Get hotel by ID
- `GET /hotels` — Get all hotels

**Rating Service**
- `POST /ratings` — Create rating
- `GET /ratings/user/{userId}` — Get ratings by user
- `GET /ratings/hotel/{hotelId}` — Get ratings by hotel

---

## Getting Started

### Prerequisites
- Java 21
- Maven
- MySQL, MongoDB, and PostgreSQL running locally (or update connection strings to your instances)
- An Okta developer account (for OAuth2 credentials)

### Clone the repository
```bash
git clone https://github.com/tripathiharsh95/microservices-hotel-rating-system.git
cd microservices-hotel-rating-system
```

### Configure
- Set up MySQL, MongoDB, and PostgreSQL connection details in each service's `application.yml`
- Add your Okta OAuth2 credentials (issuer URI, client ID/secret)

### Run order
```bash
# 1. Start Config Server
# 2. Start Eureka Server (Service Registry)
# 3. Start User Service, Hotel Service, Rating Service
# 4. Start API Gateway
```

Once all services are registered with Eureka, all requests can be routed through the API Gateway.

---

## Testing

All endpoints were tested using Postman. A collection covering User, Hotel, and Rating service endpoints is included in the `/postman` folder (add your exported collection here).

---

## Learning Outcomes

This project was built to practice:
- Designing and deploying independent microservices
- Service discovery and centralized configuration with Spring Cloud
- Comparing declarative vs. imperative inter-service communication
- Securing REST APIs with OAuth2 and Spring Security
- Choosing the right database per service (polyglot persistence) instead of defaulting to one database for everything

---

## Author

**Harsh Tripathi**
GitHub: [github.com/tripathiharsh95](https://github.com/tripathiharsh95)
LinkedIn: [linkedin.com/in/tripathiharsh95](https://linkedin.com/in/tripathiharsh95)

---

If you found this project useful, consider giving it a ⭐!
