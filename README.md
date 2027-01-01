## Day 16 – JWT Authentication and Role-Based Authorization

### Overview

Implemented Spring Security with JSON Web Token (JWT) authentication to protect the E-commerce Product Catalogue REST API.

### Technologies

- Spring Boot 4.2.1
- Spring Security
- JWT (JJWT 0.13.0)
- BCrypt Password Encoding
- MySQL 8.0
- JPA / Hibernate

### Authentication Features

- User registration and login.
- JWT token generation and validation.
- Password hashing using BCrypt.
- Stateless session management.
- Role-based access control.
- Custom authentication and access-denied responses.
- Admin account initialization through environment variables.

### API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/products/**` | USER / ADMIN |
| POST | `/api/products/**` | ADMIN |
| PUT | `/api/products/**` | ADMIN |
| DELETE | `/api/products/**` | ADMIN |

### Environment Configuration

Configure these environment variables before starting the application:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET` – Base64-encoded secret key.
- `ADMIN_USERNAME`
- `ADMIN_PASSWORD`

Never commit passwords or JWT secrets to GitHub.

### Testing Authentication

1. Register a user using `/api/auth/register`.
2. Login using `/api/auth/login`.
3. Copy the JWT token returned by the login API.
4. Add the token under Postman → Authorization → Bearer Token.
5. Test endpoints according to the user's role.

Expected authorization behaviour:

- Unauthenticated protected requests: `401 Unauthorized`.
- USER attempting admin-only operations: `403 Forbidden`.
- ADMIN can access admin-only product operations.

### Security Design Notes

- BCrypt is used for password hashing.
- JWT authentication avoids server-side session storage.
- CSRF protection is disabled for this stateless Bearer-token API.
- JWT secrets and database credentials are supplied externally.
- Authentication and authorization are handled through Spring Security filters.

### Trade-offs

- JWT supports stateless authentication but requires careful secret management.
- Role-based authorization provides access control but requires correct role assignment.
- Token expiration limits the lifetime of compromised tokens.
- Production deployments should use HTTPS and securely managed secrets.

