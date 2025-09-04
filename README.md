# FoodTruckFestival App

A **Spring Boot** web application for managing and exploring food truck festivals.  
The project was developed as part of the **Enterprise Web Development: Java** course during my studies.
It demonstrates knowledge of things like Spring Boot, Security, JPA, validation, REST APIs.

## 📖 Features

### User Roles
- **Admin**
  - Add and edit festivals
  - View registrations and ticket availability
- **User**
  - Register for upcoming festivals (with ticket validation)
  - Write and read reviews after attending a festival

### Core Functionalities
- Festival overview
- Festival detail pages with extra information and actions
- Secure registration system with constraints (max. tickets per user/festival)
- Review system with rating (1–5 stars) and comments
- Internationalization with resource bundles (messages, validation, UI labels)
- Authentication and authorization via **Spring Security**
- REST API for fetching category-specific festivals and ticket availability
- Reactive WebClient integration
- Input validation with **Jakarta Validation** annotations and custom validators
- Error handling with controller advice and error pages

## 🛠️ Tech Stack
- **Java 17+**
- **Spring Boot**
- **Thymeleaf**
- **Spring Security**
- **Spring Data JPA (Hibernate)**
- **MySQL**
- **Reactive WebClient**
- **Jakarta Validation**
- **JUnit** (unit testing)

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven
- MySQL database

### Installation
1. Clone the repository:
```
   git clone https://github.com/milandhondt/FoodtruckFestival-App.git
   cd FoodtruckFestival-App
```

2. Configure the database in `application.properties`:
```
   spring.datasource.url=jdbc:mysql://localhost:3306/foodtruckfestival
   spring.datasource.username=your-username
   spring.datasource.password=your-password
   spring.jpa.hibernate.ddl-auto=update
```

3. Run the application

4. Access the app in your browser via http://localhost:8080/login

### Default Roles
- **Admin**: Add and edit functionality to festivals  
  - Login: `admin` / `password`
- **User**: Register for and review festivals  
  - Login: `regular` / `password`
