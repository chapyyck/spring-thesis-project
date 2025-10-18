
# 📚 Library Management System

A **full-stack web application** for managing a small library — developed as a **university thesis project** using **Java Spring Boot**, **Thymeleaf**, **PostgreSQL** and **Bootstrap** for styles.  

The system digitalizes traditional library workflows, allowing convenient institution management.
It addresses the challenges faced by small libraries in digital transformation by providing a simple and reliable web-based platform to manage books and readers.

### 🔍 Main goals:
- Digitize the book management process, adapting it to the needs of a specific library.
- Provide a user-friendly web interface for both librarians and readers.
- Guarantee data security and a simple user experience.

---

## 🛠 Technologies

| Technology                | Purpose |
|---------------------------|----------|
| **Java 23 / Spring Boot** | Backend framework handling business logic, routing, and data access |
| **PostgreSQL**            | Relational database for storing users and books |
| **Hibernate (JPA)**       | ORM for mapping Java entities to database tables |
| **Thymeleaf**             | Server-side template engine for rendering dynamic HTML |
| **Spring Security**       | Authentication, authorization, and password encryption |
| **Spring Validator**      | Input validation for user forms and data integrity checks |
| **Bootstrap 5**           | Responsive and modern UI components |
| **Maven**                 | Build and dependency management |

---

## ✨ Features

- 👤 User registration and login
- 🔒 Role-based access: *ADMIN* and *USER*
- 📖 CRUD operations
- 🔍 Search books by title
- 📑 Pagination and sorting by publication year
- 🕒 Automatic control of book return deadlines
- 🖼️ Cover upload, file storage, and automatic removal of old images
- 📱 Responsive design using Bootstrap
- 🧩 DTO architecture and field validation
- ✏️ Validation when editing personal data — prevents use of existing data

---

## 🧱 Architecture

The application follows the **MVC (Model-View-Controller)** pattern:

- **Models:** Main entities of the application.
   - `src/main/java/LibraryApplication/models`

- **Views:** HTML pages rendered with Thymeleaf.
   - `src/main/resources/templates/`

- **Controller:** Handles user requests and communicates with services.
   - `src/main/java/LibraryApplication/controllers`

**Other Layers:**
- `config/` — configuration for the application
- `repositories/` — interfaces for data access, extending `JpaRepository`.
- `services/` — business logic of the application, called by controllers.
- `security/` — class `PersonDetails` for authentication and authorization.
- `dto/` — data transfer objects.

---

## ⚙️ Installation

### Prerequisites
- Java 23+
- Maven 3+
- PostgreSQL (running locally)

### Steps
1. **Clone the repository**
   ```bash
   git clone https://github.com/chapyyck/spring-thesis-project
   cd spring-thesis-project

2. **Create a PostgreSQL database**

    ```bash
    CREATE DATABASE library_db;

3. **Configure src/main/resources/application.properties:**

    ```bash
    spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
    spring.datasource.username=your_username
    spring.datasource.password=your_password

4. **Run the application**

    ```bash
    mvn spring-boot:run

5. **Open *http://localhost:8080***

---

## 🖼 Some Screenshots

**Search page** showing results for the letter “M”:

<img src="screenshots/search-letter-m.png" alt="Search Page – Results for M" width="600px">

**Book details page** as viewed by an administrator:

<img src="screenshots/selected-book.png" alt="Selected Book – Admin View" width="600px">

---

## 🚀 Future Improvements

- Implement user book recommendations based on reading activity and ensure popular books are available on shelves
- Add review and rating system, allowing users to leave feedback after confirming ownership of a book
- Integrate online reading or audiobook functionality directly on the website
- Introduce a chat between librarian and readers for real-time support