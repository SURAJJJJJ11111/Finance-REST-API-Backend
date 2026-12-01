# Finance REST API Backend
Prototype for a fictional Indore distributor. Java 21, Spring Boot, PostgreSQL, Redis.

```mermaid
flowchart LR
 Client --> Security[JWT and rate filter] --> Controller --> Service --> Repository --> PostgreSQL
 Service --> Redis
```

Copy `.env.example` to `.env`, replace every value with unique secrets (JWT secret at least 32 characters), then `docker compose up --build`. Swagger: http://localhost:8080/swagger-ui.html. Import postman.json and set password to USER_PASSWORD; run login first. Use admin or staff credentials for privileged operations. Static OpenAPI is supplied; runtime spec is /v3/api-docs. Run `mvn verify` with Java 21 for JaCoCo report at target/site/jacoco/index.html. Run `k6 run -e TOKEN=<token> load.js` with a fresh token. Do not commit .env.

Five resources expose list/search/pagination, get, create, update and delete. Admin can write all; staff can create/update non-customer resources; users can write their own expenses/budgets and read only their own records. Customer owner is a unique natural key referenced by other records. Monetary amounts use decimal rupees; seed converts lakhs, retains scheduled and paid dates separately, and divides historical raw price by split factor. These are illustrative transformations, not a full ingestion engine. Demo accounts are configured from environment variables; no account registration. Redis caches a shared market price for 60 seconds. Rate limit is per IP per second, in memory, single instance only. Production requires TLS, distributed limits, persistent user management, issuer/audience validation, secret rotation, audit trail, richer financial domain fields and security review.

## Verification status
Not compiled or executed in the authoring environment (Maven/Docker unavailable). Unit tests and Postman checks are provided but coverage and load results are not measured. 75% coverage and 200 rps at p95 <300 ms are targets, not results. Run individual Postman requests with appropriate roles; CRUD requests are illustrative and not an automated end-to-end suite. No real financial data.
