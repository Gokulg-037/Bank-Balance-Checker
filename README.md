# Bank Balance Checker using Java JDBC

A beginner-friendly Java project that connects to a MySQL database using JDBC to retrieve and display bank account details based on Account ID.

## Technologies Used
- Java
- JDBC
- MySQL

## Features
- Connects Java application to MySQL database.
- Retrieves bank account details using Account ID.
- Uses PreparedStatement to execute SQL queries.
- Displays account holder name and available balance.
- Handles invalid account IDs.

## JDBC Concepts Covered
- DriverManager
- Connection
- PreparedStatement
- ResultSet
- executeQuery()

## Database Setup

1. Create a database named `bank_db`.
2. Create an `accounts` table.
3. Insert sample account records.
4. Configure your MySQL username and password in the Java program.

## How to Run

1. Clone this repository.
2. Add MySQL Connector/J to your project.
3. Execute the SQL commands to create the database and table.
4. Update the database connection credentials.
5. Run `BankBalanceChecker.java`.

## Sample Output

```text
Database Connected Successfully!

Enter Account ID: 101

Account Details
Name: Arun
Account ID: 101
Balance: ₹15000.0
```

## Learning Outcome

This project demonstrates how Java applications interact with relational databases using JDBC and how SQL query results are retrieved and processed in Java.
