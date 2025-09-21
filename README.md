# Spring Boot Book Management System

## Description
This is a Spring Boot application for managing books in a bookstore. Users can:
- Add new books
- Edit existing books
- Delete books
- Add books to a personal bag
- View and remove books from the "My Books" section

## Technologies Used
- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- Thymeleaf
- PostgreSQL
- Spring DevTools
- Bootstrap 4

## Features
- CRUD operations on books (Create, Read, Update, Delete)
- Personal book list ("My Books")
- Responsive UI with Bootstrap
- Database integration using PostgreSQL
- Simple and intuitive interface for book management

## Setup & Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/book-management-system.git
   cd book-management-system
````

2. **Configure the database**
   Open `src/main/resources/application.properties` and update the PostgreSQL credentials:

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/bookdb
   spring.datasource.username=postgres
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Build the project**

   ```bash
   mvn clean install
   ```

4. **Run the project**

   ```bash
   mvn spring-boot:run
   ```

5. **Open in browser**
   [http://localhost:8080/]

```