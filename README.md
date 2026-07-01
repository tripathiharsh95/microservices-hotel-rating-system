#  Hotel Rating System - Spring Boot Microservices

A scalable **Hotel Rating System** built using **Spring Boot Microservices Architecture**. The project demonstrates how multiple independent services communicate using **REST APIs**, **OpenFeign**, and **RestTemplate**, while leveraging **Spring Cloud** components for service discovery, centralized configuration, and API routing.

---

##  Features

- Microservices-based architecture
- User, Hotel, and Rating Management
- API Gateway for request routing
- Eureka Service Registry for service discovery
- Spring Cloud Config Server for centralized configuration
- Inter-service communication using:
  - OpenFeign Client
  - RestTemplate
- OAuth2 Authentication using Okta
- Spring Security Integration
- Centralized Exception Handling
- RESTful APIs
- Maven Multi-Service Project
- Layered Architecture (Controller → Service → Repository)

---

##  Microservices Included

| Service | Description |
|----------|-------------|
| **API Gateway** | Routes incoming requests to appropriate microservices |
| **Service Registry (Eureka)** | Registers and discovers all microservices |
| **Config Server** | Provides centralized configuration for all services |
| **User Service** | Manages user information and retrieves hotel ratings |
| **Hotel Service** | Manages hotel details |
| **Rating Service** | Stores and manages hotel ratings |

---

##  Tech Stack

### Backend
- Java 21
- Spring Boot 3
- Spring MVC
- Spring Data JPA
- Spring Security
- OAuth2 (Okta)

### Spring Cloud
- Spring Cloud Gateway
- Eureka Server
- Config Server
- OpenFeign

### Database
- MySQL

### Build Tool
- Maven

### Tools
- IntelliJ IDEA
- Postman
- Git
- GitHub

---

##  Project Structure

```
Hotel-Rating-Microservices
│
├── ApiGateway
├── ConfigServer
├── HotelService
├── RatingService
├── ServiceRegistry
└── UserService
```

---

##  Architecture

```
                Client
                  │
                  ▼
            API Gateway
                  │
      ┌───────────┼───────────┐
      ▼           ▼           ▼
 User Service  Hotel Service Rating Service
      │            │             │
      └───────┬────┴─────────────┘
              │
        Eureka Server
              │
        Config Server
```

---

##  Microservice Communication

### OpenFeign
- User Service → Hotel Service

### RestTemplate
- User Service → Rating Service

---

##  Security

- OAuth2 Authentication
- Okta Integration
- Spring Security
- Token-based Authorization

---

##  REST APIs

### User Service
- Create User
- Get User by ID
- Get All Users

### Hotel Service
- Create Hotel
- Get Hotel by ID
- Get All Hotels

### Rating Service
- Create Rating
- Get Ratings by User
- Get Ratings by Hotel

---

##  Getting Started

### Clone Repository

```bash
git clone https://github.com/your-username/hotel-rating-microservices.git
```

### Navigate to Project

```bash
cd hotel-rating-microservices
```

### Configure

- Configure MySQL
- Update application.yml
- Configure Okta credentials
- Start Config Server
- Start Eureka Server
- Start all Microservices
- Start API Gateway

---

##  Technologies Demonstrated

- Microservices Architecture
- API Gateway Pattern
- Service Discovery
- Centralized Configuration
- OAuth2 Authentication
- Spring Security
- REST APIs
- OpenFeign
- RestTemplate
- Distributed System Communication
- Exception Handling
- Layered Architecture

---

##  Learning Outcomes

This project demonstrates:

- Building scalable microservices
- Secure REST APIs
- Service-to-service communication
- Spring Cloud ecosystem
- Authentication & Authorization
- Distributed architecture using Spring Boot

---

##  Author

**Harsh Tripathi**

GitHub: https://github.com/your-username

LinkedIn: https://linkedin.com/in/your-linkedin

---

##  If you found this project useful, don't forget to give it a Star!
