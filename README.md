# Library Management System

A Java web application for managing a library, built with Servlets and Maven.

## Features
Add, view, search (by title, author, genre) and delete books
Console version with book, member and transaction management
Layered design: model, service and web (servlet) packages
JUnit tests for the book service

## Requirements
JDK 17
Apache Maven 3.9 or newer

## How to run the web app
Clone the repository
Open a terminal in the project folder
Run: mvn jetty:run
Open http://localhost:8080/books in a browser

## How to run the tests
Run: mvn test

## Project structure
model - Book, Member, Transaction classes
service - business logic (BookService, MemberService, TransactionService, NotificationService)
web - servlets (BookServlet, AppContextListener)
webapp - static pages (index.html)
src/test - JUnit tests

## Limitations and future work
Data is stored in memory (no database yet); JDBC/MySQL integration is planned
Passwords are stored as plain text; hashing is planned
Members and transactions pages for the web version are planned

## Author
Priyanshu Singh Tomar