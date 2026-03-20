# 🏓 Pickleball Learning Platform

## 📌 Overview

A web-based learning platform that connects students with pickleball coaches, providing video tutorials, booking system, and online learning features.

---

## 🚀 Tech Stack

* **Backend:** Spring Boot 3, Java 17
* **Database:** SQL Server
* **ORM:** Spring Data JPA, Hibernate
* **Frontend:** Thymeleaf, CSS, JavaScript
* **Security:** Spring Security, BCrypt

---

## 🏗 Architecture

* Follows **Controller – Service – Repository pattern**
* RESTful-oriented design
* Layered architecture for scalability and maintainability

---

## ✨ Features

### 🔐 Authentication & Authorization

* User registration & login
* Role-based access (Student / Coach)
* Secure password hashing with BCrypt

### 👤 User & Profile

* Profile management with avatar upload
* Coach certification management

### 🎥 Learning System

* Video library (21+ videos categorized by level)
* Blog system with pagination

### 📅 Booking System

* Schedule booking between students and coaches
* Manage learning sessions based on skills & experience

### 💳 Payment Integration

* Integrated VNPay (handled via backend PHP service)

---

## 🗄 Database

* Designed relational database using SQL Server
* Entities include:

  * User
  * Video
  * Booking
  * Blog

✔ Implemented using **JPA/Hibernate mapping**

---

## ⚙️ Installation

1. Clone project:

```bash id="p1j9wa"
git clone <your-repo-link>
```

2. Configure database:

* Update `application.properties`

3. Run project:

```bash id="ab3l2k"
# If Maven is installed globally
mvn spring-boot:run

# Or use Maven wrapper in this project (Windows)
.\mvnw.cmd spring-boot:run

# Unix/macOS
./mvnw spring-boot:run
```

---

## 💡 Highlights

* Built backend system using **Spring Boot with layered architecture**
* Implemented authentication & role-based authorization
* Designed booking system and learning content management
* Integrated external payment service (VNPay)

---

## 📷 Demo

![alt text](<Screenshot 2026-03-20 125103.png>) ![alt text](<Screenshot 2026-03-20 124341.png>)
---

## 👤 Author

Nguyễn Thị Hoài Linh
