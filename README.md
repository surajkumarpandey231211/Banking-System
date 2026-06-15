# Banking System Using Java JDBC

A simple Banking Management System developed using Java and JDBC with MySQL database integration. This project demonstrates CRUD operations, transaction handling, and layered architecture using DAO and Service design patterns.

## Features

* Create New Account
* View Account Details
* Deposit Money
* Withdraw Money
* Transfer Money Between Accounts
* MySQL Database Integration
* JDBC Connectivity
* Layered Architecture (DAO, Service, Model)

## Technologies Used

* Java
* JDBC
* MySQL
* OOP Concepts
* VS Code / IntelliJ IDEA

## Project Structure

```
BankingSystemJDBC/
│
├── src/
│   ├── main/
│   │   └── Main.java
│   │
│   ├── config/
│   │   └── DBConnection.java
│   │
│   ├── model/
│   │   └── Account.java
│   │
│   ├── dao/
│   │   └── AccountDAO.java
│   │
│   ├── service/
│   │   └── BankService.java
│   │
│   └── util/
│       └── InputUtil.java
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar
│
└── sql/
    └── schema.sql
```

## Database Setup

Create the database and table using the following SQL:

```sql
CREATE DATABASE banking_db;

USE banking_db;

CREATE TABLE account (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    balance DOUBLE
);
```

## Configure Database Connection

Update the following values in `DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/banking_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

## Compile Project

```bash
javac -d out -cp ".;lib/mysql-connector-j-9.7.0.jar" src\config\DBConnection.java src\model\Account.java src\dao\AccountDAO.java src\service\BankService.java src\util\InputUtil.java src\main\Main.java
```

## Run Project

```bash
java -cp ".;out;lib/mysql-connector-j-9.7.0.jar" main.Main
```

## Sample Output

```
===== BANK MENU =====
1. Create Account
2. View Account
3. Deposit
4. Withdraw
5. Transfer
6. Exit
```

### Create Account

```
Enter Name: Suraj
Enter Initial Balance: 5000

Account Created. ID = 1
```

### View Account

```
ID: 1
Name: Suraj
Balance: 5000.0
```

## Learning Outcomes

* JDBC Connectivity
* SQL Operations
* Java Collections & OOP
* Layered Project Structure
* Exception Handling
* Database Transactions

## Future Enhancements

* User Authentication
* Account PIN Verification
* Transaction History
* Spring Boot REST API
* Web-Based User Interface
* Email Notifications

