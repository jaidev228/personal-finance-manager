# Personal Finance Manager - Microservices Application

A microservices-based personal finance management system built with Spring Boot 3.2.5, Spring Cloud, and Eureka Service Discovery.

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Building the Project](#building-the-project)
- [Running the Services](#running-the-services)
- [API Endpoints](#api-endpoints)
- [Example API Calls](#example-api-calls)
- [Service Discovery](#service-discovery)
- [Troubleshooting](#troubleshooting)

## 🎯 Overview

This application demonstrates a microservices architecture with the following services:

- **Discovery Server** (Port 8761) - Eureka service registry for service discovery
- **Budget Service** (Port 8081) - Manages budget CRUD operations
- **Expense Service** (Port 8082) - Handles expense creation with budget validation
- **Notification Service** (Port 8083) - Stores notifications when budgets are exceeded
- **API Gateway** (Port 8080) - Single entry point for all API requests with load balancing

## 🏗️ Architecture

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │
       ▼
┌─────────────┐
│   Gateway   │ (Port 8080)
│  (Routing)  │
└──────┬──────┘
       │
       ├──────────────┬──────────────┬──────────────┐
       ▼              ▼              ▼              ▼
┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐
│ Budget   │  │ Expense  │  │Notification│ │ Discovery│
│ Service  │  │ Service  │  │  Service  │ │  Server  │
│ (8081)   │  │ (8082)   │  │  (8083)   │ │  (8761)  │
└──────────┘  └──────────┘  └──────────┘  └──────────┘
```

**Flow:**
1. Client sends request to API Gateway
2. Gateway routes to appropriate service using Eureka service discovery
3. Expense Service validates budget by calling Budget Service
4. If budget exceeded, Expense Service triggers Notification Service
5. All services register with Eureka Discovery Server

## 📦 Prerequisites

- **Java 17 or higher** (Java 21 recommended)
- **Maven 3.6+**

## 📁 Project Structure

```
personal-finance-manager/
├── discovery-server/      # Eureka service registry
├── budget-service/        # Budget management service
├── expense-service/       # Expense management service
├── notification-service/  # Notification service
├── gateway/              # API Gateway
├── pom.xml              # Parent POM
└── docker-compose.yml   # Docker Compose configuration
```

## 🔨 Building the Project

### Build All Services

```bash
# Navigate to project root
cd personal-finance-manager

# Build all services (skips tests for faster build)
mvn -T 1C -Dmaven.test.skip=true clean package
```

### Build Individual Service

```bash
# Build specific service
mvn -Dmaven.test.skip=true clean package -pl budget-service
```

## 🚀 Running the Services

### Method 1: Using the Startup Script (Recommended)

A convenient startup script is provided to run all services:

```bash
# Make script executable (if not already)
chmod +x start-services.sh

# Start all services
./start-services.sh
```

This script will:
1. Start Discovery Server first
2. Wait 10 seconds for it to initialize
3. Start Budget Service
4. Start Notification Service
5. Start Expense Service
6. Start Gateway

**Output:**
```
Starting Discovery Server...
Discovery Server started with PID: 12345
Starting Budget Service...
Budget Service started with PID: 12346
...
All services started!
```

### Method 2: Manual Startup

Start services in the following order:

#### 1. Start Discovery Server
```bash
java -jar discovery-server/target/discovery-server-0.0.1-SNAPSHOT.war
```

#### 2. Start Budget Service
```bash
java -jar budget-service/target/budget-service-0.0.1-SNAPSHOT.war
```

#### 3. Start Notification Service
```bash
java -jar notification-service/target/notification-service-0.0.1-SNAPSHOT.war
```

#### 4. Start Expense Service
```bash
java -jar expense-service/target/expense-service-0.0.1-SNAPSHOT.war
```

#### 5. Start Gateway
```bash
java -jar gateway/target/gateway-0.0.1-SNAPSHOT.war
```

### Method 3: Using Docker Compose

```bash
# Build and start all services
docker-compose up --build
```

### Verify Services are Running

Check service health:
```bash
# Discovery Server
curl http://localhost:8761/actuator/health

# Budget Service
curl http://localhost:8081/actuator/health

# Expense Service
curl http://localhost:8082/actuator/health

# Notification Service
curl http://localhost:8083/actuator/health

# Gateway
curl http://localhost:8080/actuator/health
```

All should return: `{"status":"UP"}`

## 📡 API Endpoints

### Base URLs

- **Direct Service Access:**
  - Budget Service: `http://localhost:8081`
  - Expense Service: `http://localhost:8082`
  - Notification Service: `http://localhost:8083`

- **Via API Gateway:**
  - Gateway: `http://localhost:8080`

### Service Not Registering with Eureka

**Check:**
1. Discovery Server is running: `curl http://localhost:8761/actuator/health`
2. Service configuration has correct Eureka URL in `application.properties`
3. Wait 10-15 seconds after starting services for registration


## 📚 Additional Resources

### Swagger/OpenAPI Documentation

Access Swagger UI for interactive API documentation and testing:

- **Budget Service:** `http://localhost:8081/swagger-ui/index.html`
- **Expense Service:** `http://localhost:8082/swagger-ui/index.html`
- **Notification Service:** `http://localhost:8083/swagger-ui/index.html`

**API Documentation (JSON):**
- Budget Service: `http://localhost:8081/v3/api-docs`
- Expense Service: `http://localhost:8082/v3/api-docs`
- Notification Service: `http://localhost:8083/v3/api-docs`

**Features:**
- ✅ Interactive API testing directly from the browser
- ✅ Complete API documentation with request/response schemas
- ✅ Try-it-out functionality for all endpoints
- ✅ Model definitions and examples
- ✅ Response codes and error descriptions

### H2 Database Console

Access in-memory H2 database consoles:

- Budget Service: `http://localhost:8081/h2-console`
  - JDBC URL: `jdbc:h2:mem:budgetdb`
  - Username: `sa`
  - Password: (empty)

- Expense Service: `http://localhost:8082/h2-console`
  - JDBC URL: `jdbc:h2:mem:expensedb`

- Notification Service: `http://localhost:8083/h2-console`
  - JDBC URL: `jdbc:h2:mem:notificationdb`

### Actuator Endpoints

All services expose Spring Boot Actuator endpoints:

- Health: `http://localhost:{port}/actuator/health`
- Info: `http://localhost:{port}/actuator/info`
- Metrics: `http://localhost:{port}/actuator/metrics`
- Prometheus: `http://localhost:{port}/actuator/prometheus`

## 🔧 Configuration

### Service Ports

Default ports (can be changed in `application.properties`):
- Discovery Server: 8761
- Budget Service: 8081
- Expense Service: 8082
- Notification Service: 8083
- Gateway: 8080

### Eureka Configuration

All services are configured to connect to Eureka at:
```
http://localhost:8761/eureka/
```

## 📝 Notes

- Services use in-memory H2 databases (data is lost on restart)
- Circuit breaker and retry mechanisms are configured for resilience
- Gateway provides load balancing and routing
- All services support health checks via Actuator

