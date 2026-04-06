# Banking Application - Starter Project

A simple Spring Boot banking application that serves as the foundation for ADK agent development.

## Current Features

- Customer Management (CRUD operations)
- Basic account structure
- REST API endpoints
- H2 in-memory database
- JUnit test examples

## Project Structure

```
banking-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/banking/
│   │   │   ├── BankingApplication.java
│   │   │   ├── controller/
│   │   │   │   └── CustomerController.java
│   │   │   ├── model/
│   │   │   │   ├── Customer.java
│   │   │   │   └── Account.java
│   │   │   ├── repository/
│   │   │   │   ├── CustomerRepository.java
│   │   │   │   └── AccountRepository.java
│   │   │   └── service/
│   │   │       └── CustomerService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/banking/
│           └── service/
│               └── CustomerServiceTest.java
└── pom.xml
```

## Building and Running

```bash
# Build the project
mvn clean install

# Run tests
mvn test

# Run the application
mvn spring-boot:run
```

## API Endpoints

Once running, access the API at `http://localhost:8080`

### Customer Endpoints

- `POST /api/customers` - Create a new customer
- `GET /api/customers` - Get all customers
- `GET /api/customers/{id}` - Get customer by ID
- `PUT /api/customers/{id}` - Update customer
- `DELETE /api/customers/{id}` - Delete customer

### H2 Console

Access the H2 database console at `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:bankingdb`
- Username: `sa`
- Password: (leave blank)

## Future Features (for ADK Agents to Implement)

The following features are intentionally missing and will be added by the ADK agents:

1. Account Management Service
   - Create savings/checking accounts
   - Account number generation
   - Balance management

2. Transaction Processing
   - Deposits
   - Withdrawals
   - Transfers between accounts
   - Transaction history

3. Account Types
   - Savings account with interest calculation
   - Checking account with overdraft protection
   - Money market accounts

4. Security Features
   - Authentication
   - Authorization
   - Audit logging

5. Additional Features
   - Statement generation
   - Account closure
   - Fee management
   - Alert notifications

## Testing

The project includes basic unit tests. Run them with:

```bash
mvn test
```

Coverage report can be generated with:

```bash
mvn clean test jacoco:report
```

## Notes for Agents

- Use the existing package structure (`com.example.banking`)
- Follow Spring Boot best practices
- Write tests for all new services
- Use Lombok annotations to reduce boilerplate
- Keep controllers thin, business logic in services
- Use proper HTTP status codes in REST endpoints
