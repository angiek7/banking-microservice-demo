<<<<<<< HEAD
# Banking Microservice Demo

Spring Boot REST API for a simplified banking domain (users, accounts, transfers).  
Includes **JWT auth**, **PostgreSQL**, **OpenAPI (Swagger)** and **Docker Compose**.

## ✨ Features
- Java 17 + Spring Boot 3
- JWT authentication (login → token → access protected endpoints)
- JPA + PostgreSQL
- OpenAPI docs at `/swagger-ui.html`
- Docker & Docker Compose for easy setup

## 🚀 Quick Start
```bash
# 1) Build & run with Docker (recommended)
docker compose up --build

# 2) Local (requires Postgres at localhost:5432)
./mvnw spring-boot:run  # or: mvn spring-boot:run
```

### Test
- `POST /api/auth/login` with body `{ "username": "admin", "password": "admin" }` → get JWT
- Use `Authorization: Bearer <token>` for protected endpoints:
  - `GET /api/accounts`

## 🔐 Default Users
On startup, an in-memory admin user is created (admin/admin). Replace with DB users in `UserService` as needed.

## ⚙️ Env Vars
- `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`

---

> For demo/portfolio purposes. Not for production usage without hardening.
=======
# banking-microservice-demo
>>>>>>> 6496d25106021e9121a7a5c6013f067ebde3a0a6
