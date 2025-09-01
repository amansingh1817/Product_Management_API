# Product Management API

A comprehensive RESTful API built with Spring Boot for managing products with CRUD operations, JWT authentication, validation, and database persistence.

## Features

- **CRUD Operations**: Full Create, Read, Update, Delete functionality for products
- **JWT Authentication**: Secure authentication using JSON Web Tokens
- **Role-based Authorization**: Admin and User roles with different permissions
- **Input Validation**: Bean validation with custom error messages
- **Global Exception Handling**: Centralized error handling with detailed responses
- **Database Support**: MySQL, PostgreSQL, and H2 (for testing)
- **API Documentation**: Interactive Swagger UI documentation
- **Pagination & Sorting**: Efficient data retrieval with pagination
- **Search Functionality**: Advanced product search with multiple criteria
- **Soft Delete**: Products are deactivated instead of permanently deleted

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security 6**
- **Spring Data JPA**
- **MySQL/PostgreSQL/H2**
- **JWT (JSON Web Tokens)**
- **Bean Validation (JSR 380)**
- **Swagger/OpenAPI 3**
- **Maven**
- **JUnit 5** (for testing)

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+ or PostgreSQL 12+ (or use H2 for testing)
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## Quick Start

### 1. Clone and Setup

```bash
git clone <repository-url>
cd product-api
```

### 2. Database Setup

#### Option A: MySQL (Recommended)
```sql
CREATE DATABASE productdb;
CREATE USER 'productuser'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON productdb.* TO 'productuser'@'localhost';
FLUSH PRIVILEGES;
```

Then update `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/productdb?createDatabaseIfNotExist=true
    username: productuser
    password: password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

#### Option B: PostgreSQL
```sql
CREATE DATABASE productdb;
CREATE USER productuser WITH PASSWORD 'password';
GRANT ALL PRIVILEGES ON DATABASE productdb TO productuser;
```

Then update `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/productdb
    username: productuser
    password: password
    driver-class-name: org.postgresql.Driver
  jpa:
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
```

#### Option C: H2 (In-Memory - for testing)
Update `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
    username: sa
    password: password
  h2:
    console:
      enabled: true
  jpa:
    properties:
      hibernate:
        dialect: org.hibernate.dialect.H2Dialect
```

### 3. Build and Run

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Verify Installation

- **Health Check**: http://localhost:8080/actuator/health
- **API Documentation**: http://localhost:8080/swagger-ui.html
- **H2 Console** (if using H2): http://localhost:8080/h2-console

### 5. Default Users

The application creates default users on startup:

| Username | Password | Role | Email |
|----------|----------|------|-------|
| `admin` | `admin123` | ADMIN | admin@example.com |
| `user` | `user123` | USER | user@example.com |

## API Documentation

Once the application is running, access the interactive API documentation:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

## API Endpoints

### Authentication Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/login` | User login | No |
| POST | `/api/auth/register` | User registration | No |

### Product Endpoints

| Method | Endpoint | Description | Auth Required | Role Required |
|--------|----------|-------------|---------------|---------------|
| GET | `/api/products` | Get all products (paginated) | Yes | USER/ADMIN |
| GET | `/api/products/active` | Get active products | Yes | USER/ADMIN |
| GET | `/api/products/{id}` | Get product by ID | Yes | USER/ADMIN |
| GET | `/api/products/search` | Search products | Yes | USER/ADMIN |
| POST | `/api/products` | Create new product | Yes | ADMIN |
| PUT | `/api/products/{id}` | Update product | Yes | ADMIN |
| DELETE | `/api/products/{id}` | Delete product (soft) | Yes | ADMIN |

## Usage Examples

### 1. Register a New User

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newuser",
    "email": "newuser@example.com",
    "password": "password123"
  }'
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "username": "newuser",
  "email": "newuser@example.com",
  "role": "USER"
}
```

### 2. Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "username": "admin",
  "email": "admin@example.com",
  "role": "ADMIN"
}
```

### 3. Get All Products (with pagination)

```bash
curl -X GET "http://localhost:8080/api/products?page=0&size=5&sortBy=name&sortDir=asc" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 4. Create a Product (Admin only)

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Mouse",
    "description": "High-precision gaming mouse with RGB lighting",
    "price": 79.99,
    "stockQuantity": 25
  }'
```

### 5. Search Products

```bash
curl -X GET "http://localhost:8080/api/products/search?name=gaming&minPrice=50&maxPrice=200" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 6. Update a Product

```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Product Name",
    "description": "Updated description",
    "price": 99.99,
    "stockQuantity": 30
  }'
```

### 7. Delete a Product (Soft Delete)

```bash
curl -X DELETE http://localhost:8080/api/products/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Testing with Postman

1. **Import Collection**: Create a new Postman collection
2. **Set Base URL**: `http://localhost:8080`
3. **Authentication**: Use Bearer Token with JWT from login response
4. **Environment Variables**: Set `{{baseUrl}}` and `{{token}}` variables

### Sample Postman Requests:

1. **Login** → Save token to environment variable
2. **Get Products** → Use saved token
3. **Create Product** → Admin token required
4. **Test all CRUD operations**

## Project Structure

```
src/main/java/com/example/productapi/
├── config/
│   ├── DataLoader.java              # Sample data initialization
│   ├── OpenApiConfig.java           # Swagger configuration
│   └── SecurityConfig.java          # Security configuration
├── controller/
│   ├── AuthController.java          # Authentication endpoints
│   └── ProductController.java       # Product CRUD endpoints
├── dto/
│   ├── ProductDTO.java             # Product data transfer object
│   ├── AuthRequest.java            # Login request
│   ├── AuthResponse.java           # Login response
│   ├── RegisterRequest.java        # Registration request
│   └── ErrorResponse.java          # Error response format
├── entity/
│   ├── Product.java                # Product entity
│   └── User.java                   # User entity
├── exception/
│   ├── GlobalExceptionHandler.java # Global error handling
│   ├── ResourceNotFoundException.java
│   ├── ResourceAlreadyExistsException.java
│   └── InvalidRequestException.java
├── repository/
│   ├── ProductRepository.java      # Product data access
│   └── UserRepository.java         # User data access
├── security/
│   ├── JwtUtil.java               # JWT token utilities
│   ├── JwtRequestFilter.java      # JWT filter
│   └── JwtAuthenticationEntryPoint.java
├── service/
│   ├── ProductService.java        # Product service interface
│   ├── UserService.java          # User service interface
│   └── impl/
│       ├── ProductServiceImpl.java # Product service implementation
│       └── UserServiceImpl.java   # User service implementation
└── ProductApiApplication.java     # Main application class
```

## Configuration Files

- `application.yml` - Main configuration
- `pom.xml` - Maven dependencies
- Database scripts in `src/main/resources/`

## Security Implementation

### JWT Token Flow
1. User logs in with credentials
2. Server validates and returns JWT token
3. Client includes token in `Authorization: Bearer <token>` header
4. Server validates token for each request
5. Token expires after 24 hours (configurable)

### Role-based Access
- **USER**: Can view and search products
- **ADMIN**: Full CRUD operations on products

## Error Handling

The API returns standardized error responses:

```json
{
  "timestamp": "2024-01-20 10:30:45",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 999",
  "path": "/api/products/999",
  "details": []
}
```

## Validation Rules

### Product Validation
- **name**: Required, 2-100 characters
- **description**: Optional, max 500 characters
- **price**: Required, positive number, max 10 digits + 2 decimals
- **stockQuantity**: Non-negative integer

### User Validation
- **username**: Required, 3-20 characters, unique
- **email**: Required, valid email format, unique
- **password**: Required, minimum 6 characters







