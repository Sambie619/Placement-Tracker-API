# Placement Tracker

A full-stack web application to manage placement/job applications with secure authentication, company and application tracking, and dashboard analytics.

## Overview

Placement Tracker helps students and job seekers track applications from start to finish in one place.

- Create an account and log in securely
- Add and manage companies
- Add and manage applications by status
- Filter applications by stage
- View dashboard summary metrics

## Core Features

- JWT authentication (`register` / `login`)
- User-scoped CRUD for companies
- User-scoped CRUD for job applications
- Application status pipeline:
  - `APPLIED`
  - `OA`
  - `INTERVIEW`
  - `OFFER`
  - `REJECTED`
- Dashboard summary counts
- Validation + global error handling
- MySQL persistence (data remains after restart)
- Single-port app serving (`http://localhost:8080`) with Spring Boot serving React build

## Tech Stack

### Backend
- Java 17
- Spring Boot 3
- Spring Security (JWT)
- Spring Data JPA (Hibernate)
- Maven
- MySQL

### Frontend
- React 18
- Vite
- CSS

## Architecture

1. React frontend calls REST APIs under `/api/*`
2. Spring Security validates JWT for protected routes
3. Service layer applies business logic and user-scoped access rules
4. Repository layer handles persistence with JPA/Hibernate
5. MySQL stores users, companies, and applications

## API Endpoints

### Auth
- `POST /api/auth/register`
- `POST /api/auth/login`

### Companies
- `POST /api/companies`
- `GET /api/companies`
- `GET /api/companies/{id}`
- `PUT /api/companies/{id}`
- `DELETE /api/companies/{id}`

### Applications
- `POST /api/applications`
- `GET /api/applications`
- `GET /api/applications?status=APPLIED`
- `GET /api/applications/{id}`
- `PUT /api/applications/{id}`
- `DELETE /api/applications/{id}`

### Dashboard
- `GET /api/dashboard/summary`

### Health
- `GET /api/health`

## Database Setup (MySQL)

Run in MySQL Workbench:

```sql
CREATE DATABASE placement_tracker
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

Update backend config in `src/main/resources/application.properties`:

```properties
spring.application.name=placement-tracker-api
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/placement_tracker?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata
spring.datasource.username=<your-username>
spring.datasource.password=<your-password>
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false

app.jwt.secret=<base64-secret>
app.jwt.expiration-ms=86400000
```

## Run Locally

### Option A: Single-port run (recommended)

1. Build frontend:

```bash
cd frontend
npm install
npm run build
```

2. Copy build output to Spring static resources:

- Copy `frontend/dist/*` into `src/main/resources/static/`

3. Start backend (STS4 or terminal):

```bash
mvn spring-boot:run
```

4. Open app:

- `http://localhost:8080`

### Option B: Frontend dev mode (hot reload)

1. Start backend on `8080`
2. Start frontend:

```bash
cd frontend
npm run dev
```

3. Open:

- `http://localhost:5173`

## Sample Request Bodies

### Register

```json
{
  "fullName": "Aman Kumar",
  "email": "aman@example.com",
  "password": "secret123"
}
```

### Create Application

```json
{
  "companyId": 1,
  "roleTitle": "Java Backend Intern",
  "source": "LinkedIn",
  "applicationDate": "2026-03-11",
  "status": "APPLIED",
  "followUpDate": "2026-03-18",
  "notes": "Referred by senior"
}
```

## Project Structure

```text
placement-tracker-api/
|-- src/main/java/com/luminar/placementtracker
|   |-- config
|   |-- controller
|   |-- dto
|   |-- entity
|   |-- exception
|   |-- repository
|   |-- security
|   |-- service
|-- src/main/resources
|   |-- application.properties
|   |-- static (React production build served by Spring)
|-- frontend (React source)
|-- pom.xml
```

## Resume Line

Built a full-stack Placement Tracker using Spring Boot, Spring Security (JWT), JPA/Hibernate, MySQL, and React, with secure user-scoped CRUD APIs, stage-based filtering, and dashboard analytics.