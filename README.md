Distributed API Rate Limiter

Overview
Distributed API Rate Limiter is a Spring Boot application that protects APIs from excessive requests by limiting the number of requests a client can make within a configurable time window.

The system uses Redis for distributed request counting and supports multiple rate-limiting algorithms. It is designed to work across multiple application instances and provides centralized rate-limit management.

Features
> Fixed Window Rate Limiter
> Sliding Window Rate Limiter
> Token Bucket Rate Limiter
> Redis-based distributed counters
> Dynamic Rate Limit Configuration
> JWT Authentication
> API Key Authentication
> Global Exception Handling
> Request Monitoring and Logging
> Scheduler Support
> Swagger/OpenAPI Documentation
> MySQL Database Integration

Technology Stack
> Java 17
> Spring Boot 3
> Spring Web
> Spring Security
> Spring Data JPA
> Spring Data Redis
> MySQL
> Redis
> Maven
> Lombok
> Swagger OpenAPI


Project Structure

src/main/java/com/ratelimiter
│
├── config
│   ├── RedisConfig
│   ├── SecurityConfig
│   ├── SwaggerConfig
│   └── OpenApiConfig
│
├── controller
│   ├── LoginController
│   ├── ProductController
│   ├── OrderController
│   └── RateLimitConfigController
│
├── dto
│   ├── request
│   └── response
│
├── entity
│   ├── Product
│   ├── Order
│   ├── RateLimitRule
│   └── UserPrincipal
│
├── repository
│   ├── RateLimitRepository
│   ├── RedisRateLimitRepository
│   └── RateLimitRuleRepository
│
├── service
│   ├── ProductService
│   ├── OrderService
│   ├── RateLimitService
│   ├── PolicyResolverService
│   └── RateLimitConfigService
│
├── security
│   ├── JwtTokenProvider
│   ├── JwtAuthenticationFilter
│   ├── ApiKeyAuthenticationFilter
│   ├── CustomUserDetailsService
│   └── UserDetailsImpl
│
├── filter
│   └── RateLimitFilter
│
├── interceptor
│   └── RateLimitInterceptor
│
├── exception
│   ├── GlobalExceptionHandler
│   ├── RateLimitExceededException
│   ├── ResourceNotFoundException
│   └── UnauthorizedException
│
└── util
    ├── RedisKeyUtil
    ├── HeaderUtil
    ├── DateTimeUtil
    └── Constants
---------------------------------------------------------------
REST APIs

Products API
GET /api/products

Response:

[ { "id": 1, "name": "Laptop", "price": 50000 } ]
---------------------------------------------------------------
Orders API
POST /api/orders

Request:

{ "productId": 1, "quantity": 2 }

Response:

{ "message": "Order Created Successfully" }
------------------------------------------------------------------------
Get All Configurations

GET /rate-limit/config
-----------------------------------------------------------------------
Update Configuration

PUT /rate-limit/config/{id}
--------------------------------------------------------------------------
Delete Configuration

DELETE /rate-limit/config/{id}
--------------------------------------------------------------------------
Database Tables

users
Column	Type
id	BIGINT
username	VARCHAR(100)
email	VARCHAR(150)
role	VARCHAR(50)
-----------------------------------------------------------------------
Rate Limiting Algorithms

Fixed Window Algorithm 

> Counter stored in Redis
> Counter resets after configured time window
> Simple and efficient

Sliding Window Algorithm

> More accurate request tracking
> Reduces burst traffic issues

Token Bucket Algorithm
> Supports burst traffic
> Tokens generated at fixed rate
> Requests consume tokens
-----------------------------------------------------------------------------
Redis Key Design

rate_limit:user:{userId}

rate_limit:apiKey:{apiKey}

rate_limit:endpoint:{endpoint}

rate_limit:config
--------------------------------------------------------------------------------
Response Headers

X-RateLimit-Limit

X-RateLimit-Remaining

X-RateLimit-Reset
---------------------------------------------------------------------------
Exception Handling

Rate Limit Exceeded
HTTP Status:

429 Too Many Requests

Response:

{ "message": "Rate limit exceeded" }

Resource Not Found
HTTP Status:

404 Not Found
---------------------------------------------------------------------------
Running Application

Clone Repository

Build Project

mvn clean install

Run Application

mvn spring-boot:run

Application URL

http://localhost:8080

Swagger URL

http://localhost:8080/swagger-ui/index.html


------------------------------------------------------------------------------
