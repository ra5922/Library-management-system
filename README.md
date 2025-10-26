# Library Management System (Java + MySQL)

A simple console-based Library Management System built using **Java** and **MySQL (JDBC)**.

## Features
- Add books
- Issue books
- Return books
- View all books

## Requirements
- Java 8+
- MySQL Server
- JDBC Connector JAR (add it to your classpath)

## Database Setup
Run these SQL commands before running the program:

```sql
CREATE DATABASE library_db;
USE library_db;

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    author VARCHAR(100),
    issued BOOLEAN DEFAULT FALSE
);
```

## How to Run
1. Compile the code:
   ```bash
   javac -cp .;mysql-connector-j.jar src/*.java
   ```
2. Run the program:
   ```bash
   java -cp .;mysql-connector-j.jar src.Main
   ```

## Notes
- Update the DB credentials in `DBConnection.java` if needed.
- Make sure your MySQL server is running.
