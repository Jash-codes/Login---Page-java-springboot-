# 🔐 Spring Boot User Registration & Login System

A robust, secure, and modern web application built with **Java Spring Boot 3** and **Thymeleaf**. This project demonstrates a full-stack implementation of authentication and authorization using Spring Security, complete with a polished **Bootstrap 5** user interface.

![Project Status](https://img.shields.io/badge/status-active-success)
![Java Version](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen)

---

## 🚀 Features

* **User Registration:** Secure sign-up form with floating labels and validation.
* **Authentication:** Custom login system using `UserDetailsService`.
* **Password Security:** Industry-standard **BCrypt** password hashing.
* **Authorization:** Protected landing page (accessible only after login).
* **Modern UI:** Responsive design using **Bootstrap 5**, custom CSS gradients, and glass-morphism card effects.
* **Database:** Integrated **H2 In-Memory Database** for zero-configuration setup.

---

## 🛠️ Tech Stack

* **Backend:** Java 17, Spring Boot 3.3.5
* **Security:** Spring Security 6 (FilterChain, PasswordEncoder)
* **Database:** H2 Database (In-Memory), Spring Data JPA
* **Frontend:** Thymeleaf Server-Side Rendering, Bootstrap 5, CSS3
* **Build Tool:** Maven

---

## ⚙️ How to Run Locally

### Prerequisites
* Java Development Kit (JDK) 17 or higher.
* Maven (or use the included `mvnw` wrapper).
* VS Code (or IntelliJ IDEA).

### Steps
1.  **Clone or Download** this repository.
2.  **Open the project** in your IDE (VS Code).
3.  **Run the Application:**
    * Open `src/main/java/com/example/demo/DemoApplication.java`.
    * Click the **Run** (Play) button.
4.  **Access the App:**
    Open your browser and navigate to:
    ```
    http://localhost:8080/login
    ```

---

## 📖 Usage Guide

Since this project uses an **In-Memory Database (H2)**, the database is fresh every time you restart the application.

1.  **Register:**
    * Go to the login page and click **"Register here"**.
    * Fill in your details (First Name, Last Name, Email, Password).
    * Click **Sign Up**.
2.  **Login:**
    * You will be redirected to the Login page.
    * Enter the email and password you just created.
3.  **Dashboard:**
    * Upon success, you will see the protected **Welcome Dashboard**.
    * Click **Logout** in the navbar to end the session.

---

## 📊 Architecture Diagrams

### Login Sequence Flow
How the application handles a login request internally:

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant Browser
    participant Security as Spring Security
    participant Service as UserService
    participant DB as Database

    User->>Browser: Enters Credentials & Clicks Login
    Browser->>Security: POST /login
    activate Security
    Security->>Service: loadUserByUsername(email)
    activate Service
    Service->>DB: Query User by Email
    DB-->>Service: Return User Data
    Service-->>Security: Return UserDetails
    deactivate Service
    
    Note right of Security: Validates Password (BCrypt)

    alt Password Valid
        Security-->>Browser: Redirect to Homepage (/)
        Browser-->>User: Show Protected Dashboard
    else Password Invalid
        Security-->>Browser: Redirect to /login?error
        Browser-->>User: Show Error Message
    end
    deactivate Security
```
ER Diagram
```
erDiagram
    USERS ||--o{ USERS_ROLES : has
    ROLE ||--o{ USERS_ROLES : assigned
  
    USERS {
        long id PK
        string email
        string password
        string first_name
    }
    ROLE {
        long id PK
        string name
    }
  ```
📂 Project Structure
```
src/main/java/com/example/demo
├── config/             # Security & Encoder Configuration
├── model/              # JPA Entities (User, Role)
├── repository/         # Database Interfaces
├── service/            # Business Logic (UserService)
├── web/                # Controllers (Handling HTTP requests)
│   └── dto/            # Data Transfer Objects
└── DemoApplication.java # Main Entry Point

src/main/resources
├── static/css/         # Custom Styles (main.css)
├── templates/          # HTML Views (login, registration, index)
└── application.properties # Database Config
```
📜 License
```
This project is open-source and available for educational purposes.


### Tips for your README:
* **Screenshots:** If you push this to GitHub, take a screenshot of your Login page and your "Welcome" Dashboard. Save them in a folder (e.g., `screenshots/`) and link them in the README. It makes the project look much more attractive to recruiters or viewers.
* **Mermaid Support:** GitHub supports the `mermaid` blocks automatically. When you upload this file to GitHub, the diagrams will render as actual images!
```
