# Job Portal Management System

A Full-Stack Web Application built as part of the **FSAD Project** (Full Stack Application Development). This system allows employers to post and manage job opportunities and enables job seekers to browse, search, and apply for open positions.

---

## 📸 Screenshots

### 🏠 Home Page
![Home Page](home.png)

### 🔑 Login Page
![Login Page](login.png)

### 📝 Registration Page
![Registration Page](register.png)

---

## 🚀 Key Features

* **User Authentication & Authorization**: Secure login and registration using Spring Security with role-based access control (Job Seeker vs. Employer).
* **Job Posting & Management (Employers)**: 
  * Post new job openings with detailed descriptions, requirements, and salary.
  * View, edit, and update posted jobs.
  * Track and manage incoming job applications.
* **Job Applications (Job Seekers)**:
  * Browse available jobs and view details.
  * Apply for jobs and upload resumes/applications.
  * Track application status.
* **Email Notifications**: Integrated email system for status updates and notifications.

---

## 🛠️ Tech Stack

* **Backend**: Java, Spring Boot, Spring Security, Spring Data JPA
* **Frontend**: HTML5, CSS3, Thymeleaf Templates
* **Database**: MySQL
* **Build Tool**: Maven

---

## ⚙️ Setup and Installation

### Prerequisites
* Java JDK 17 or higher
* MySQL Server
* Maven (optional, wrapper is included)

### Database Configuration
1. Open MySQL and create a database named `student_db`:
   ```sql
   CREATE DATABASE student_db;
   ```
2. Update the credentials in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```

### Running the Application
1. Navigate to the root directory of the project.
2. Run the application using the Maven wrapper:
   * **Windows (Command Prompt / PowerShell)**:
     ```cmd
     mvnw.cmd spring-boot:run
     ```
   * **Mac / Linux**:
     ```bash
     ./mvnw spring-boot:run
     ```
3. Open your browser and navigate to:
   ```
   http://localhost:8081
   ```
