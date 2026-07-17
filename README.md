# Login Module Project

This is a Java Web Application built using **Servlets, JSP, and JDBC**.  
It provides a secure system for user registration, login, session management, and logout with MySQL database connectivity.

## Features
- User Registration and Login
- Session Management and Logout
- JSP pages for interactive UI
- JDBC for database connectivity
- MySQL Connector integration

## Project Structure
- `src/main/java` → Servlets and JDBC helper classes
- `src/main/webapp` → JSP pages and web resources
- `WEB-INF/lib` → MySQL Connector JAR

## DAO Layer Configuration
In the DAO classes (e.g., `ConnectionObject.java`), update the following values to match your local database setup:
```java
String url = "jdbc:mysql://localhost:3306/your_database";
String user = "your_username";
String password = "your_password";
