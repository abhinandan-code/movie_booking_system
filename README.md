# 🎬 Movie Booking System

A high-performance, concurrent movie ticket booking backend built with Spring Boot**, leveraging Redis** for distributed locking and Apache Kafka** for asynchronous event-driven booking confirmation.

---

## 🚀 Key Features
- Secure Authentication**: JWT-based auth with Access & Refresh token rotation  
- Concurrency Control**: Atomic seat locking using Redis Lua Scripts to prevent race conditions  
- Event-Driven Architecture**: Asynchronous payment processing and booking confirmation via Kafka (KRaft mode)  
- Data Integrity**: Pessimistic locking at the database level to ensure zero double-bookings  
- API Documentation**: Fully interactive documentation via Swagger/OpenAPI  

---

## 🛠 Tech Stack
- Backend**: Java 17, Spring Boot 3.x  
- Database**: MySQL / PostgreSQL (JPA/Hibernate)  
- Caching/Locking**: Redis (Atomic Lua Scripts)  
- Messaging**: Apache Kafka (KRaft)  
- Security**: Spring Security & JJWT  
- Infrastructure**: Docker & Docker Compose  

---

## 🏗 System Architecture
The system follows a non-blocking UI approach** where seats are temporarily held in Redis before being committed to the permanent database.

---

## 🚦 Getting Started

### Prerequisites
- Docker Desktop  
- Java 17+  
- Maven  

### Step 1: Clone the repository
```bash
git clone https://github.com/abhinandan-code/movie_booking_system.git
cd movie_booking_system
```

### Step 2: Spin up Infrastructure
Launch Redis and Kafka using the optimized Docker configuration:
```bash
docker-compose up -d
```
### Step 3: Run the Application
```bash
mvn spring-boot:run
```
## 🗺️ Project Roadmap
---
### 🟢 PHASE 1: Project Setup (FOUNDATION)
### Create Spring Boot project (Java 17)
- Add Maven dependencies:
	- spring-boot-starter-web
	- spring-boot-starter-data-jpa
	- spring-boot-starter-security
	- spring-boot-starter-validation
	- spring-boot-starter-data-redis
	- spring-kafka
	- jjwt (api, impl, jackson)
	- springdoc-openapi (Swagger)
	- MySQL/Postgres driver
	- Lombok
- Configure application.yml
- Verify application starts
---
🟢 PHASE 2: Docker Infrastructure
- Install Docker Desktop
- Create docker-compose.yml
- Add Redis container
- Add Kafka container (KRaft mode – apache/kafka)
- Run docker compose up -d
- Verify:
	- docker ps
	- Redis running on 6379
	- Kafka running on 9092
---
🟢 PHASE 3: Database Design (JPA)
- Create entities: User, Booking, ShowSeat, Payment, RefreshToken
- Create enums: Role (USER, ADMIN), BookingStatus, SeatStatus, PaymentStatus
- Create repositories: UserRepository, BookingRepository, ShowSeatRepository, PaymentRepository, RefreshTokenRepository
---
🟢 PHASE 4: Authentication & Security (VERY IMPORTANT)
- Implement BCrypt password encoder
- Create JWT utility class
- Implement JWT authentication filter
- Configure Spring Security
- Create Auth APIs: Register, Login, Access/Refresh token, Logout
- Role-based access:
	- USER → booking APIs
	- ADMIN → admin APIs
---
🟢 PHASE 5: Redis Seat Locking (CORE FEATURE)
- Configure RedisTemplate
- Add Lua script (lock_seats.lua)
- Implement LuaSeatLockService
- Validate: multi-seat atomic locking, TTL auto-expiry, lock failure handling
---
🟢 PHASE 6: Booking Feature (MAIN FUNCTIONALITY)
- Create BookingService
- Implement: Lock seats API, INITIATED state, DB pessimistic lock (FOR UPDATE), prevent double booking, calculate booking amount
---
🟢 PHASE 7: Payment + Kafka (ASYNC FLOW)
- Configure Kafka
- Create Kafka topic
- Implement mock PaymentService
- Publish payment success event
- Create Kafka consumer
- On event: confirm booking, mark seats BOOKED, update booking status
---
🟢 PHASE 8: Controllers & APIs
- BookingController, PaymentController, AuthController, AdminController
- Use DTOs (no entity exposure)
- Validate requests
- Return proper HTTP status codes
---
🟢 PHASE 9: Exception Handling
- Create custom exceptions: SeatAlreadyLockedException, InvalidCredentialsException
- Implement GlobalExceptionHandler
- Map exceptions to HTTP responses
---
🟢 PHASE 10: Swagger & Testing
- Add Swagger configuration
- Enable JWT authorization in Swagger
- Test APIs using Swagger UI
- Verify booking flow end-to-end
---
🟢 PHASE 11: Final Validation (IMPORTANT)
- Redis lock works under concurrency
- Kafka confirms booking asynchronously
- Token expiry works
- Logout revokes refresh tokens
- No double booking possible
---
🟢 PHASE 12: Optional (Advanced / Interview Boost)
- Dockerize Spring Boot app
- Add MySQL to Docker Compose
- Add concurrency tests (100 threads)
- Add idempotency for payments
- Generate final PDF / README
---
## 📖 API Documentation
Once the application is running, you can explore the APIs at: 
```
👉 http://localhost:8080/swagger-ui/index.html
```
