# LoginApp

A simple registration and login web app built with JSP, Servlets and MySQL.

## Features
- User registration and login
- Welcome page with logout
- Error messages for a wrong password, unknown user or taken username
- Input validation in JavaScript and Java
- Passwords stored as salted hashes (PBKDF2)
- ML-DSA-65 post-quantum signature demo (doesn't secure the login)

## Tech Stack
Java 25 (compiled for Java 8, except the ML-DSA demo, which needs Java 24+ to run), JSP, Servlets, JDBC, MySQL, Maven, Tomcat 9

## Setup
Create the database in MySQL:

    CREATE DATABASE loginapp;
    USE loginapp;
    CREATE TABLE users (
      username VARCHAR(20) PRIMARY KEY,
      password VARCHAR(100) NOT NULL
    );

## Run
    export DB_PASSWORD='your-mysql-password'
    mvn clean package
    cp target/LoginApp.war "$(brew --prefix tomcat@9)/libexec/webapps/"
    "$(brew --prefix tomcat@9)/libexec/bin/catalina.sh" start

Open http://localhost:8080/LoginApp/login.jsp