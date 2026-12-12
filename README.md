# 🚀 Spring Data JPA Practice

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=26&pause=1000&color=36BCF7&center=true&vCenter=true&width=600&lines=Spring+Boot+%2B+Spring+Data+JPA;Learning+Database+Integration;Building+RESTful+CRUD+APIs" alt="Animated Typing SVG" />

<br/>

![Java](https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen?style=for-the-badge&logo=springboot)
![JPA](https://img.shields.io/badge/Spring%20Data-JPA-blue?style=for-the-badge)
![H2](https://img.shields.io/badge/Database-H2-lightgrey?style=for-the-badge&logo=h2)

</div>

---

## 📌 About The Project

This project is a practical implementation of **Spring Data JPA** using Spring Boot.

The main goal is to understand how to integrate a database with a Spring Boot application and perform CRUD operations without manually writing SQL queries for basic database operations.

## 🛠️ Technologies Used

- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- H2 In-Memory Database
- Maven
- REST API

## 🏗️ Project Architecture

```text
Client
   |
   v
HomeController
   |
   v
ServiceController
   |
   v
ProductRepo
   |
   v
H2 Database
```

## ⚡ Features

- Create new products
- Retrieve all products
- Retrieve a product by ID
- Update existing products
- Delete products
- Automatic table generation using JPA
- Database integration with H2

## 📡 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/Create` | Create product |
| GET | `/Product` | Get all products |
| GET | `/Product/{id}` | Get product by ID |
| PUT | `/Update` | Update product |
| DELETE | `/Delete/{id}` | Delete product |

## 🧪 API Examples

### 1. Create Product

```bash
curl -X POST http://localhost:8080/Create \
-H "Content-Type: application/json" \
-d '{"Name":"Laptop","price":75000}'
```

### 2. Get All Products

```bash
curl http://localhost:8080/Product
```

### 3. Get Product By ID

```bash
curl http://localhost:8080/Product/1
```

### 4. Update Product

```bash
curl -X PUT http://localhost:8080/Update \
-H "Content-Type: application/json" \
-d '{"id":1,"Name":"Gaming Laptop","price":95000}'
```

### 5. Delete Product

```bash
curl -X DELETE http://localhost:8080/Delete/1
```

## 🗄️ Database

This project uses the H2 In-Memory Database.

**H2 Console:**

```text
http://localhost:8080/h2-console
```

**Database Configuration:**

```properties
spring.datasource.url=jdbc:h2:mem:productdb
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## ▶️ Run Locally

Clone the repository:

```bash
git clone YOUR_REPOSITORY_URL
```

Navigate to project:

```bash
cd Spring-Data-JPA-Practice
```

Run the application:

```bash
mvn spring-boot:run
```

Application runs at:

```text
http://localhost:8080
```

## 📚 What I Learned

- Understanding JPA and ORM
- Integrating H2 Database with Spring Boot
- Using JpaRepository
- Performing CRUD operations
- Understanding Entity and Repository layers
- Working with REST API endpoints

---

<div align="center">

### 💻 Learning by Building, Growing by Practicing!

**Developed as part of my Java Backend Development Journey.**

</div>