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
## 📸 API Demo

### 1. Create a Payment

The client sends a POST request to create a new payment.

The API returns **201 Created** and initially sets the payment status to **PENDING** while the payment is being processed.

![Create Payment](create-payment.png.png)

---

### 2. Check Payment Status

The client can use the generated `paymentId` to retrieve the payment.

After asynchronous processing is completed, the payment status changes from **PENDING** to **SUCCESS**.

![Payment Success](get-payment-success.png.png)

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