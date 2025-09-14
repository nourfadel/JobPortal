# JobPortal

A **Spring Boot** web application that serves as a job portal, connecting **Recruiters** with **Job Seekers**.

---

## 📌 Overview

This project allows:
- **Recruiters** to create profiles and post job listings.
- **Job Seekers** to create profiles, browse jobs, save jobs, and apply for them.
- Different user roles with dedicated services and pages.
- A dynamic web interface using Thymeleaf templates.

---

## 🛠️ Tech Stack

- **Java 17+**
- **Spring Boot**
- **Spring MVC**
- **Spring Data JPA**
- **Thymeleaf**
- **Maven**
- **MySQL** (or H2 for testing)

---

## 📁 Project Structure

```bash
jobportal/
├── src/
│   ├── main/
│   │   ├── java/com/luv2code/jobportal/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── services/
│   │   │   └── config/
│   │   └── resources/
│   │       ├── templates/
│   │       └── application.properties
├── pom.xml
└── README.md
