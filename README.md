<div align="center">

# 🏦 BankPro - Banking Management System

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![H2 Database](https://img.shields.io/badge/H2-Database-lightblue.svg)](https://www.h2database.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

**A comprehensive RESTful API for banking operations built with Spring Boot, featuring customer management, account handling, and transaction processing with robust security and validation.**

[Features](#-features) • [Quick Start](#-quick-start) • [API Documentation](#-api-documentation) • [Screenshots](#-api-testing-screenshots) • [Contributing](#-contributing)

</div>

---

## 🚀 Features

<table>
<tr>
<td width="50%">

### 💼 Core Functionality
- ✅ **Customer Management**: Complete CRUD operations
- ✅ **Account Management**: Savings & Current accounts
- ✅ **Transaction Processing**: Credit/Debit with validation
- ✅ **Transaction History**: Paginated with date filtering
- ✅ **Balance Tracking**: Real-time balance updates

</td>
<td width="50%">

### 🔒 Security & Validation
- ✅ **Role-Based Access Control**: Admin/User permissions
- ✅ **HTTP Basic Authentication**: Secure endpoints
- ✅ **Input Validation**: Jakarta Bean Validation
- ✅ **Exception Handling**: Centralized error management
- ✅ **Data Integrity**: Comprehensive validation rules

</td>
</tr>
<tr>
<td width="50%">

### ⚙️ Technical Features
- ✅ **RESTful API Design**: Resource-based endpoints
- ✅ **JPA/Hibernate**: Advanced ORM capabilities
- ✅ **Custom Queries**: Optimized database operations
- ✅ **DTO Pattern**: Clean data transfer layer

</td>
<td width="50%">

### 📊 Performance & Scalability
- ✅ **Pagination Support**: Efficient data retrieval
- ✅ **Lazy Loading**: Optimized entity relationships
- ✅ **Connection Pooling**: Database optimization
- ✅ **Caching Ready**: Prepared for caching layers

</td>
</tr>
</table>

## 🛠️ Technology Stack

<div align="center">

| Category | Technology | Version | Purpose |
|:--------:|:----------:|:-------:|:-------:|
| **Framework** | ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat&logo=spring-boot&logoColor=white) | 3.5.4 | Main Framework |
| **Language** | ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=java&logoColor=white) | 17 | Programming Language |
| **Security** | ![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?style=flat&logo=spring&logoColor=white) | Latest | Authentication & Authorization |
| **Database** | ![H2](https://img.shields.io/badge/H2-1E90FF?style=flat&logo=database&logoColor=white) | Latest | In-Memory Database |
| **ORM** | ![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=flat&logo=hibernate&logoColor=white) | Latest | Object-Relational Mapping |
| **Build Tool** | ![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat&logo=apache-maven&logoColor=white) | 3.6+ | Dependency Management |
| **Validation** | ![Jakarta](https://img.shields.io/badge/Jakarta-EE-orange?style=flat) | Latest | Bean Validation |

</div>

## 📋 Prerequisites

<div align="center">

| Requirement | Version | Download Link |
|:-----------:|:-------:|:-------------:|
| ☕ **Java** | 17+ | [Download JDK](https://www.oracle.com/java/technologies/downloads/) |
| 📦 **Maven** | 3.6+ | [Download Maven](https://maven.apache.org/download.cgi) |
| 💻 **IDE** | Latest | [IntelliJ IDEA](https://www.jetbrains.com/idea/) / [VS Code](https://code.visualstudio.com/) |
| 🔧 **Postman** | Latest | [Download Postman](https://www.postman.com/downloads/) |

</div>

## 🚀 Quick Start

<div align="center">

### 🎯 Get BankPro Running in 3 Steps!

</div>

```bash
# 📥 1. Clone the Repository
git clone <repository-url>
cd BankPro

# 🔨 2. Build the Project
mvn clean install

# 🚀 3. Run the Application
mvn spring-boot:run
```

<div align="center">

🎉 **Application will start on** `http://localhost:8080`

</div>

### 🗄️ Access H2 Database Console

<div align="center">

| Property | Value |
|:--------:|:-----:|
| **URL** | `http://localhost:8080/h2-console` |
| **JDBC URL** | `jdbc:h2:mem:testdb` |
| **Username** | `sa` |
| **Password** | *(leave empty)* |

</div>

## 🔐 Authentication & Authorization

<div align="center">

### 👥 User Roles & Permissions

</div>

| 👤 Username | 🔑 Password | 🏅 Role | 📝 Permissions | 📊 Access Level |
|:----------:|:-------------:|:------:|:---------------:|:-------------:|
| **admin** | `adminpassword` | 🔴 **ADMIN** | Full CRUD operations | **100%** |
| **user** | `userpassword` | 🔵 **USER** | Read-only access | **25%** |

<div align="center">

### 🔒 Security Features

🔐 **HTTP Basic Authentication** • 🚪 **Role-Based Access Control** • 🛡️ **Input Validation** • ⚠️ **Error Handling**

</div>

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Customer Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/customers` | Create customer | ADMIN |
| GET | `/customers` | Get all customers | USER/ADMIN |
| GET | `/customers/{id}` | Get customer by ID | USER/ADMIN |
| GET | `/customers/name/{name}` | Get customer by name | USER/ADMIN |
| PUT | `/customers/{id}` | Update customer | ADMIN |
| DELETE | `/customers/{id}` | Delete customer | ADMIN |

### Account Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/accounts` | Create account | ADMIN |
| GET | `/accounts` | Get all accounts | USER/ADMIN |
| GET | `/accounts/{id}` | Get account by ID | USER/ADMIN |
| PUT | `/accounts/{id}` | Update account | ADMIN |
| DELETE | `/accounts/{id}` | Delete account | ADMIN |

### Transaction Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/transactions` | Create transaction | ADMIN |
| GET | `/transactions` | Get all transactions | USER/ADMIN |
| GET | `/transactions/{id}` | Get transaction by ID | USER/ADMIN |
| GET | `/transactions/account/{accountId}` | Get paginated transactions by account | USER/ADMIN |
| PUT | `/transactions/{id}` | Update transaction | ADMIN |
| DELETE | `/transactions/{id}` | Delete transaction | ADMIN |

## 📝 Request/Response Examples

### Create Customer
```bash
POST /api/customers
Authorization: Basic admin:adminpassword
Content-Type: application/json

{
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "1234567890"
}
```

**Response:**
```json
{
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "1234567890",
    "accountCount": 0
}
```

### Create Account
```bash
POST /api/accounts
Authorization: Basic admin:adminpassword
Content-Type: application/json

{
    "accountNumber": "ACC001",
    "accountType": "Savings",
    "balance": 5000.0,
    "customerId": 1
}
```

### Create Transaction
```bash
POST /api/transactions
Authorization: Basic admin:adminpassword
Content-Type: application/json

{
    "transactionDate": "2024-01-15",
    "amount": 1000.0,
    "transactionType": "Credit",
    "accountId": 1
}
```

### Get Paginated Transactions
```bash
GET /api/transactions/account/1?startDate=2024-01-01&endDate=2024-12-31&page=0&size=10&sort=transactionDate,desc
Authorization: Basic user:userpassword
```

## ✅ Validation Rules

### Customer
- **Name**: Required, not blank
- **Email**: Required, valid email format
- **Phone**: Required, exactly 10 digits

### Account
- **Account Number**: Required, not blank
- **Account Type**: Required, must be "Savings" or "Current"
- **Balance**: Required, must be positive
- **Customer ID**: Required, must exist

### Transaction
- **Transaction Date**: Required
- **Amount**: Required, must be positive
- **Transaction Type**: Required, must be "Credit" or "Debit"
- **Account ID**: Required, must exist

## 🚨 Error Handling

The application provides comprehensive error handling with appropriate HTTP status codes:

- **400 Bad Request**: Validation errors, insufficient balance
- **404 Not Found**: Entity not found
- **409 Conflict**: Duplicate data
- **500 Internal Server Error**: Unexpected errors

**Error Response Format:**
```json
{
    "message": "Customer not found with id: 999",
    "status": 404,
    "timestamp": "2024-01-15T10:30:00"
}
```

## 🗄️ Database Schema

### Entities
- **Customer**: id, name, email, phone
- **Account**: id, accountNumber, accountType, balance, customerId
- **Transaction**: id, transactionDate, amount, transactionType, accountId

### Relationships
- Customer → Account (One-to-Many)
- Account → Transaction (One-to-Many)

## 🧪 Sample Data

The application loads sample data on startup:

**Customers:**
- John Doe (john@example.com)
- Jane Smith (jane@example.com)

**Accounts:**
- ACC001 (Savings, $5000, John's account)
- ACC002 (Current, $10000, Jane's account)

**Transactions:**
- Credit $1000 to John's account
- Debit $500 from John's account
- Credit $2000 to Jane's account

## 🔧 Configuration

### Application Properties
```properties
# Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true

# JPA Configuration
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

## 🚀 Deployment

### Building for Production
```bash
mvn clean package
java -jar target/BankPro-0.0.1-SNAPSHOT.jar
```

### Docker (Optional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/BankPro-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📸 API Testing Screenshots

### Use Postman to test your APIs:

#### 1. Create a New Customer
*Screenshot placeholder: Show POST request to create customer with request body and successful response*

![Create Customer Screenshot](image.png)
---

#### 2. Open an Account for the Customer
*Screenshot placeholder: Show POST request to create account linked to customer*

![Create Account Screenshot](image-1.png)

---

#### 3. Perform a Money Transfer (Credit Transaction)
*Screenshot placeholder: Show POST request to create credit transaction*

![Money Transfer Screenshot](image-2.png)

---

#### 4. Fetch Transaction History for an Account
*Screenshot placeholder: Show GET request with pagination parameters and transaction list response*

![Transaction History Screenshot](image-3.png)

---

#### 5. Security - Unauthorized Access Attempt
*Screenshot placeholder: Show 403/401 error when user tries admin operation*

![Security Error Screenshot](image-4.png)

---

#### 6. Validation Error Example
*Screenshot placeholder: Show validation error response for invalid input*

![Validation Error Screenshot](image-5.png)

---

#### 7. H2 Database Console
*Screenshot placeholder: Show H2 console with database tables and sample data*

![H2 Console Screenshot](image-6.png)

---

## 🧪 Testing

### Manual Testing
Use the provided API examples with tools like:
- **Postman** (Recommended)
- cURL
- REST Client extensions
- Insomnia

### Automated Testing
```bash
mvn test
```

## 📁 Project Structure

```
BankPro/
├── 📄 README.md                           # Project documentation
├── 📄 pom.xml                             # Maven configuration
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/com/example/BankPro/
│   │   │   ├── 📂 config/                  # 🔧 Security & Configuration
│   │   │   │   └── SecurityConfig.java    # HTTP Basic Auth & Role-based access
│   │   │   ├── 📂 controller/              # 🎮 REST API Controllers
│   │   │   │   ├── CustomerController.java # Customer CRUD endpoints
│   │   │   │   ├── AccountController.java  # Account management endpoints
│   │   │   │   └── TransactionController.java # Transaction & transfer endpoints
│   │   │   ├── 📂 dto/                     # 📦 Data Transfer Objects
│   │   │   │   ├── CustomerRequestDto.java # Customer input validation
│   │   │   │   ├── CustomerResponseDto.java # Customer API response
│   │   │   │   ├── AccountRequestDto.java  # Account input validation
│   │   │   │   ├── AccountResponseDto.java # Account API response
│   │   │   │   ├── TransactionRequestDto.java # Transaction input validation
│   │   │   │   └── TransactionResponseDto.java # Transaction API response
│   │   │   ├── 📂 entity/                  # 🗃️ JPA Database Entities
│   │   │   │   ├── Customer.java          # Customer table mapping
│   │   │   │   ├── Account.java           # Account table mapping
│   │   │   │   └── Transaction.java       # Transaction table mapping
│   │   │   ├── 📂 exceptions/             # ⚠️ Custom Exception Handling
│   │   │   │   ├── EntityNotFoundException.java # 404 errors
│   │   │   │   ├── InsufficientBalanceException.java # Balance validation
│   │   │   │   ├── ErrorResponse.java     # Structured error responses
│   │   │   │   └── GlobalExceptionHandler.java # Centralized error handling
│   │   │   ├── 📂 mapper/                 # 🔄 Entity-DTO Converters
│   │   │   │   ├── CustomerMapper.java    # Customer entity ↔ DTO mapping
│   │   │   │   ├── AccountMapper.java     # Account entity ↔ DTO mapping
│   │   │   │   └── TransactionMapper.java # Transaction entity ↔ DTO mapping
│   │   │   ├── 📂 repository/             # 🗄️ Data Access Layer
│   │   │   │   ├── CustomerRepository.java # Customer database operations
│   │   │   │   ├── AccountRepository.java # Account database operations
│   │   │   │   └── TransactionRepository.java # Transaction queries & pagination
│   │   │   ├── 📂 service/                # 💼 Business Logic Layer
│   │   │   │   ├── CustomerService.java   # Customer service interface
│   │   │   │   ├── CustomerServiceImpl.java # Customer business logic
│   │   │   │   ├── AccountService.java    # Account service interface
│   │   │   │   ├── AccountServiceImpl.java # Account business logic
│   │   │   │   ├── TransactionService.java # Transaction service interface
│   │   │   │   └── TransactionServiceImpl.java # Transaction business logic
│   │   │   └── 📄 BankProApplication.java  # 🚀 Spring Boot main class
│   │   └── 📂 resources/
│   │       ├── 📄 application.properties  # App configuration
│   │       └── 📂 static/                 # Static web resources (if any)
│   └── 📂 test/                           # 🧪 Test Classes
│       └── 📂 java/com/example/BankPro/
│           ├── 📂 controller/             # Controller unit tests
│           ├── 📂 service/                # Service layer tests
│           └── 📂 repository/             # Repository integration tests
├── 📂 target/                             # 🎯 Maven build output
│   └── BankPro-0.0.1-SNAPSHOT.jar       # Executable JAR file
└── 📂 screenshots/                        # 📸 API testing screenshots
    ├── create-customer.png
    ├── create-account.png
    ├── money-transfer.png
    ├── transaction-history.png
    ├── security-error.png
    ├── validation-error.png
    └── h2-console.png
```

### 🏗️ Architecture Overview

- **📱 Presentation Layer**: Controllers handle HTTP requests/responses
- **💼 Business Layer**: Services contain business logic and validation
- **🗄️ Data Layer**: Repositories manage database operations
- **🔄 Mapping Layer**: Mappers convert between entities and DTOs
- **⚠️ Exception Layer**: Centralized error handling and custom exceptions
- **🔧 Configuration Layer**: Security and application configuration

# 2️⃣ **Debugging Challenge** (10 marks)

## 🐛 **Buggy Code:**
```java
@Transactional
public void transferMoney(String fromAccount, String toAccount, double amount) {
    Account sender = accountRepository.findByAccountNumber(fromAccount);
    Account receiver = accountRepository.findByAccountNumber(toAccount);

    if(sender.getBalance() < amount) {
        throw new RuntimeException("Insufficient funds");
    }

    sender.setBalance(sender.getBalance() - amount);
    receiver.setBalance(receiver.getBalance() + amount);
}
```

## 🔍 **Issues Identified:**

### 1. **Null Pointer Exception Risk**
- **Problem**: No null checks for sender/receiver accounts
- **Impact**: NPE if account numbers don't exist

### 2. **Missing Data Persistence**
- **Problem**: Balance changes not saved to database
- **Impact**: Changes lost after transaction

### 3. **Poor Exception Handling**
- **Problem**: Generic RuntimeException used
- **Impact**: Poor error messaging and HTTP status codes

### 4. **Missing Input Validation**
- **Problem**: No validation for amount, account numbers
- **Impact**: Invalid transfers possible

### 5. **Same Account Transfer**
- **Problem**: No check for self-transfer
- **Impact**: Unnecessary processing

## ✅ **Fixed Code:**
```java
@Transactional
public TransferResponseDto transferMoney(String fromAccount, String toAccount, double amount) {
    // Input validation
    if(amount <= 0) {
        throw new IllegalArgumentException("Transfer amount must be positive");
    }
    
    if(fromAccount.equals(toAccount)) {
        throw new IllegalArgumentException("Cannot transfer to same account");
    }
    
    // Find accounts with null checks
    Account sender = accountRepository.findByAccountNumber(fromAccount);
    if(sender == null) {
        throw new EntityNotFoundException("Sender account not found: " + fromAccount);
    }
    
    Account receiver = accountRepository.findByAccountNumber(toAccount);
    if(receiver == null) {
        throw new EntityNotFoundException("Receiver account not found: " + toAccount);
    }
    
    // Balance validation
    if(sender.getBalance() < amount) {
        throw new InsufficientBalanceException("Insufficient funds. Available: " + sender.getBalance());
    }
    
    // Perform transfer
    sender.setBalance(sender.getBalance() - amount);
    receiver.setBalance(receiver.getBalance() + amount);
    
    // Save changes to database
    accountRepository.save(sender);
    accountRepository.save(receiver);
    
    // Create transaction records
    createTransactionRecord(sender.getId(), amount, "Debit");
    createTransactionRecord(receiver.getId(), amount, "Credit");
    
    return new TransferResponseDto("Transfer successful", amount, fromAccount, toAccount);
}

private void createTransactionRecord(Long accountId, double amount, String type) {
    Transaction transaction = new Transaction();
    transaction.setAccountId(accountId);
    transaction.setAmount(amount);
    transaction.setTransactionType(type);
    transaction.setTransactionDate(LocalDate.now());
    transactionRepository.save(transaction);
}
```

## 📋 **Corrections Summary:**

| Issue | Fix Applied | Benefit |
|-------|-------------|----------|
| **Null Safety** | Added null checks for accounts | Prevents NPE crashes |
| **Data Persistence** | Added `accountRepository.save()` | Changes persist in database |
| **Exception Handling** | Used custom exceptions | Better error messages & HTTP codes |
| **Input Validation** | Added amount & account validation | Prevents invalid transfers |
| **Transaction Records** | Created debit/credit transaction logs | Maintains audit trail |
| **Return Value** | Added response DTO | Provides transfer confirmation |
| **Self-Transfer Check** | Prevents same account transfers | Avoids unnecessary processing |

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For support and questions, please contact the development team or create an issue in the repository.

---

<div align="center">

## 👨‍💻 About the Author

**Lokeshwaran M**


---


</div>