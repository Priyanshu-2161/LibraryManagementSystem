# Library Management System

A Java application for managing a library. It has a console version (Librarian and Member roles) and a browser version built with Servlets.

## Features
- Role-based login: Librarian and Member (console     version)
- Book, member, transaction and notification management (console version)
- Web page to add, view, search (title, author, genre) and delete books
- Layered design: model, service and web packages
- JUnit tests for the book service

## Requirements
- JDK 17
- Apache Maven 3.9 or newer

## How to run the web app
1. Clone the repository
2. Open a terminal in the project folder
3. Run: mvn jetty:run
4. Open http://localhost:8080/books in a browser

## How to run the tests
Run: 'mvn test'

## Project structure
- 'model' - Book, Member, Transaction
- 'service' - BookService, MemberService, TransactionService, NotificationService
- 'web' - BookServlet, AppContextListener
- 'webapp' - index.html
- 'src/test' - JUnit tests

## Limitations and future work
- Data is stored in memory; JDBC/MySQL integration is planned
- Passwords are stored as plain text; hashing is planned
- Members and transactions pages for the web version are planned

## Author
Priyanshu Singh Tomar
