# Forma — full-stack commerce starter

A responsive React storefront with a Java 21 / Spring Boot API, PostgreSQL persistence, stateless JWT authentication, role-protected catalogue writes, and transactional order placement with row-locked inventory updates.

## Stack

- Frontend: React 18, Vite, Tailwind CSS, Axios, Lucide
- Backend: Java 21, Spring Boot 3.4, Spring Web, Spring Security, Spring Data JPA, Bean Validation, JJWT
- Database: PostgreSQL 16
- Local infrastructure: Docker Compose (PostgreSQL + Redis service reserved for later caching/queues)

## Run locally

1. Install Docker Desktop / Docker Engine and Compose.
2. Copy `.env.example` to `.env` and replace the development secrets.
3. Start the stack:

   ```bash
   docker compose up --build
   ```

4. Open the storefront at http://localhost:5173. API health is at http://localhost:8080/api/health.

The API seeds a small sample catalogue on an empty database. PostgreSQL data is stored in the `pgdata` volume.

### Run services separately

Backend (Java 21 + Maven):

```bash
cd backend
mvn spring-boot:run
```

Frontend (Node 20+):

```bash
cd frontend
npm install
npm run dev
```

Set `VITE_API_URL` to the API base URL if it is not `http://localhost:8080/api`.

## Implemented functionality

- Responsive storefront, catalogue cards, category filtering, text search, cart drawer, quantity controls and INR formatting.
- Customer registration and login with BCrypt password hashing and signed, expiring JWTs.
- Public product read API with search/category filters and pagination.
- Admin-role-only product create/update/soft-delete endpoints.
- Authenticated order creation and order history/detail endpoints.
- Order totals calculated by the server; stock checked and decremented transactionally while product rows are locked.
- Validation for registration and order payloads, plus basic API error responses.

## API overview

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| GET | `/api/health` | Public | Health check |
| POST | `/api/auth/register` | Public | Create customer account |
| POST | `/api/auth/login` | Public | Authenticate and receive JWT |
| GET | `/api/products?q=&category=&page=0&size=24&sort=name` | Public | Browse/search catalogue |
| GET | `/api/products/{id}` | Public | Product details |
| POST | `/api/products` | Admin | Create product |
| PUT | `/api/products/{id}` | Admin | Update product |
| DELETE | `/api/products/{id}` | Admin | Soft-delete product |
| POST | `/api/orders` | Customer | Place order; reserves/decrements stock |
| GET | `/api/orders` | Customer | Current customer's orders |
| GET | `/api/orders/{id}` | Owner | Order details |

Send `Authorization: Bearer <token>` for protected routes. Example registration body:

```json
{"name":"Asha Rao","email":"asha@example.com","password":"StrongPass123"}
```

Example order body:

```json
{"items":[{"productId":1,"quantity":2}]}
```

## Configuration

See `.env.example`. Important settings:

- `POSTGRES_DB`, `POSTGRES_USER`, `POSTGRES_PASSWORD`
- `JWT_SECRET` — **set a random secret of at least 32 bytes for every non-local environment**
- `JWT_EXPIRY_MS` — token lifetime (default 24 hours)
- `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`
- `JPA_DDL_AUTO` — local default is `update`; use managed schema migrations for production
- `VITE_API_URL` — browser-visible API base URL

## Current scope / production checklist

This is a working commerce MVP foundation, not a fully production-ready marketplace. The provided UI supports browsing, local cart management, account sign-in/registration, and order submission. The following parts of the longer specification still need implementation before a real launch:

- Razorpay order creation, signature verification, webhook handling, payment retries/refunds and payment reconciliation. **An order currently records placement only; no payment is collected.**
- Saved addresses, checkout address/review steps, shipping/tax calculation, coupon rules, wishlist persistence, reviews, email verification and password reset.
- Full admin dashboard, admin provisioning workflow, inventory audit/stock movement history and order-status management.
- Persistent server-side carts and cart merge on sign-in; current cart is browser-memory only.
- Database migrations (Flyway/Liquibase), refresh-token rotation/revocation, login throttling, stricter CSP/rate limits, observability, backups and end-to-end tests.
- Configure exact production CORS origins and production secrets; do not use the local defaults in a public deployment.

Redis is included in Compose as an extension point but is not yet used by the API. No real payment credentials or other secrets are committed.

## Deployment

- Frontend: deploy `frontend/` as a Vercel project; configure `VITE_API_URL` to the deployed backend URL.
- Backend: deploy `backend/` to a Java-capable host such as Render; configure PostgreSQL and the environment variables above.
- Apply a managed PostgreSQL database and set CORS to the exact deployed frontend origin before opening traffic.
