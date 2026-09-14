# E-Commerce Backend API

This project is a Spring Boot-based backend for an e-commerce application. It exposes REST APIs for managing users, products, categories, brands, carts, orders, payments, reviews, wishlist items, coupons, addresses, and roles.

## Tech Stack

- Java 21
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Spring Security
- Maven
- Lombok
- Validation

## Project Overview

The application follows a layered architecture:

- `controllers` — REST controllers for API endpoints
- `services` — business logic
- `repositories` — data access layer
- `entities` — JPA entities
- `dtos` — request and response DTOs
- `utils` — common response wrappers and helper classes
- `config` — application configuration

## Main Features

- User creation and role association
- Product CRUD
- Category management
- Brand management
- Coupon validation and discounts
- Cart and cart item operations
- Order placement and retrieval
- Payment initiation and payment status update
- Product reviews
- Wishlist toggle and retrieval
- Address management

## Database Configuration

The application uses PostgreSQL and is configured in `src/main/resources/application.properties`.

Default configuration:

- URL: `jdbc:postgresql://localhost:5432/ecommerce_db`
- Username: `postgres`
- Password: `Abdul15104`
- Port: `5000`

Before running the app, create the database:

```sql
CREATE DATABASE ecommerce_db;
```

## Project Structure

```text
src/
  main/
    java/com/qudoos/ecommerce/
      advices/
      config/
      controllers/
      dtos/
      entities/
      repositories/
      services/
      utils/
  resources/
    application.properties
```

## API Modules

The project provides these REST API groups:

- `/api/app_user`
- `/api/product`
- `/api/category`
- `/api/brand`
- `/api/coupon`
- `/api/cart`
- `/api/order`
- `/api/payment`
- `/api/review`
- `/api/address`
- `/api/role`
- `/api/wishlist`

## Running the Application

### Prerequisites

- Java 21 installed
- Maven installed
- PostgreSQL running locally
- Database `ecommerce_db` created

### Run with Maven

```bash
./mvnw clean install
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:5000
```

## Security Note

Security is currently configured to allow all requests in `SecurityConfig` for development/testing purposes. This is a permissive setup and should be tightened before production use.

## Example Endpoints

### Product

```http
GET /api/product
GET /api/product/{id}
POST /api/product
PUT /api/product/update
DELETE /api/product/{id}
```

### Cart

```http
POST /api/cart/item
GET /api/cart/{userId}
PUT /api/cart/item/update
DELETE /api/cart/{id}
```

### Order

```http
POST /api/order
GET /api/order/{id}
GET /api/order/user/{userId}
```

### Payment

```http
POST /api/payment
GET /api/payment/order/{orderId}
PUT /api/payment/status
```

## Notes

- The project uses `ApiResponse` wrappers so API responses follow a consistent structure for success and payload delivery.
- Validation annotations are used across DTOs and entities to enforce request integrity.
- This repository is a backend-first API project and does not include a front-end UI.

## License

This project currently does not define a project license in the Maven configuration.
