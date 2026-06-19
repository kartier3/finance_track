# Finance Tracker Backend

A Spring Boot backend application for tracking personal finances with user authentication and transaction management.

## Technology Stack

- **Java 21** - Programming language
- **Spring Boot 3.2.0** - Application framework
- **Spring Data JPA** - Database ORM
- **Spring Security** - Authentication and authorization
- **PostgreSQL** - Database
- **Maven** - Build tool
- **Lombok** - Reduce boilerplate code
- **Validation** - Input validation

## Project Structure

```
JAVA_PROJ/
├── src/
│   ├── main/
│   │   ├── java/com/finance/
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java       # Security configuration
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java       # Authentication endpoints
│   │   │   │   └── TransactionController.java # Transaction CRUD endpoints
│   │   │   ├── model/
│   │   │   │   ├── User.java                # User entity
│   │   │   │   └── Transaction.java          # Transaction entity
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java      # User data access
│   │   │   │   └── TransactionRepository.java # Transaction data access
│   │   │   └── FinanceTrackerApplication.java # Main application class
│   │   └── resources/
│   │       └── application.properties       # Application configuration
└── pom.xml                                   # Maven dependencies
```

## Prerequisites

- **Java 21** or higher installed
- **PostgreSQL** database installed and running
- **Maven** for building the project (optional if using IDE)

## Database Setup

1. **Create the PostgreSQL database:**

```sql
CREATE DATABASE finance_tracker;
```

2. **Configure database connection** in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/finance_tracker
spring.datasource.username=postgres
spring.datasource.password=your_password
```

Update the username and password according to your PostgreSQL configuration.

## How to Run

### Using Maven

1. **Navigate to the project directory:**
```bash
cd JAVA_PROJ
```

2. **Run the application:**
```bash
mvn spring-boot:run
```

### Using IDE

1. **Import the project** as a Maven project
2. **Run** the `FinanceTrackerApplication.java` main class
3. The application will start on `http://localhost:8080`

## Configuration

The application configuration is in `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/finance_tracker
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true
```

## API Endpoints

### Authentication Endpoints

- `POST /api/auth/register` - User registration (placeholder)
- `POST /api/auth/login` - User login (placeholder)

### Transaction Endpoints

- `GET /api/transactions` - Get all transactions (requires authentication)
- `POST /api/transactions` - Create a new transaction (requires authentication)
- `GET /api/transactions/{id}` - Get transaction by ID (requires authentication)
- `PUT /api/transactions/{id}` - Update transaction (requires authentication)
- `DELETE /api/transactions/{id}` - Delete transaction (requires authentication)

## Security Configuration

- **CSRF protection** is disabled for API endpoints
- **Authentication endpoints** (`/api/auth/**`) are publicly accessible
- **All other endpoints** require authentication
- **Password encoding** uses BCrypt

## Data Models

### User
- `id` - Primary key
- `username` - Unique username
- `password` - Encrypted password
- `email` - Unique email address
- `role` - User role (default: USER)
- `createdAt` - Timestamp of creation
- `updatedAt` - Timestamp of last update

### Transaction
- `id` - Primary key
- `description` - Transaction description
- `amount` - Transaction amount
- `type` - Transaction type (INCOME/EXPENSE)
- `category` - Transaction category
- `user` - Associated user
- `createdAt` - Timestamp of creation
- `updatedAt` - Timestamp of last update

## Database Tables

The tables are automatically created by Hibernate based on the entity definitions:
- `users` - User accounts
- `transactions` - Financial transactions

## Development Notes

- The application uses `spring.jpa.hibernate.ddl-auto=update` to automatically create/update database tables
- SQL queries are logged to the console for debugging
- All dates use `LocalDateTime` from Java 8+ time API
- Input validation is enabled via Spring Validation

## Troubleshooting

### Database Connection Issues
- Ensure PostgreSQL is running
- Verify database credentials in `application.properties`
- Check that the database `finance_tracker` exists

### Port Already in Use
- Change `server.port` in `application.properties` if port 8080 is occupied

### Java Version Issues
- Ensure Java 21 is installed: `java -version`
- Update `JAVA_HOME` environment variable if needed

## License

This project is created for educational purposes.
