CREATE DATABASE bank_db;

USE bank_db;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    holder_name VARCHAR(50),
    balance DOUBLE
);

INSERT INTO accounts VALUES
(101, 'Arun', 15000),
(102, 'Kumar', 25000),
(103, 'Ravi', 10000);

