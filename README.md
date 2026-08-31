# Payment Processing System

A backend payment processing application built using Java, Spring Boot, PostgreSQL, Spring Data JPA, REST APIs, asynchronous processing, testing, and Docker.

## What this project does

This application allows a client to:

- Create a payment
- Validate payment information
- Prevent duplicate payments using an Idempotency-Key
- Store payment information in PostgreSQL
- Process payments asynchronously
- Retrieve a payment using the payment ID
- Check the payment status

## Architecture

Client / Postman  
↓  
Payment Controller  
↓  
Validation  
↓  
Payment Service  
↓  
Idempotency Check  
↓  
Payment Repository  
↓  
PostgreSQL  
↓  
Async Payment Processing  
↓  
Status Update

## Main Technologies

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- REST API
- JUnit
- Mockito
- Docker
- Docker Compose
- Maven

## Create Payment API

### Endpoint

```http
POST /payments
```

## 🚀 How to Run the Project

### Requirements

Make sure you have:

- Java 17
- Docker Desktop
- Git

### Clone the Project

```bash
git clone https://github.com/gmakstud-hue/payment-processing-system.git
cd payment-processing-system
```

### Start the Application

```bash
docker compose up --build
```

Docker Compose will start:

- Spring Boot Payment Processing Application
- PostgreSQL Database

The application runs at:

```text
http://localhost:8080
```

### Test the API

Create a payment:

```text
POST /payments
```

Check the payment:

```text
GET /payments/{paymentId}
```

## 📸 API Demo

### 1. Create a Payment

The client sends a POST request to create a new payment.

The API returns **201 Created** and initially sets the payment status to **PENDING** while the payment is being processed.

![Create Payment](create-payment.png)

---

### 2. Check Payment Status

The client can use the generated `paymentId` to retrieve the payment.

After asynchronous processing is completed, the payment status changes from **PENDING** to **SUCCESS**.

![Payment Success](get-payment-success.png)

---

## 🔄 Payment Flow

POST /payments  
↓  
Validate Request  
↓  
Check Idempotency Key  
↓  
Save Payment as PENDING  
↓  
Process Payment Asynchronously  
↓  
Update Status to SUCCESS  
↓  
GET /payments/{paymentId}  
↓  
Return Payment Status
## 🐳 Docker Deployment

The complete application can run using Docker Compose.

Docker Compose starts two containers:

- **Payment Processing App** — runs the Spring Boot REST API
- **PostgreSQL** — stores the payment information

Both containers are running successfully:

![Docker Containers Running](docker-containers-running.png)