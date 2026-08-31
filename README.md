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