
# 💼 Online Job Portal

An Online Job Portal developed using Java, Spring Boot, JSP, HTML, CSS and MySQL. The application connects job seekers with employers and makes the job application process easier.

## 🚀 Project Overview

The Online Job Portal provides two types of users:

- **Job Seeker:** Search jobs, view job details and apply for opportunities.
- **Employer:** Post jobs, view applicants and manage applications.

## 🛠️ Technologies Used

- Java
- Spring Boot
- JSP
- HTML5
- CSS3
- MySQL
- Spring Data JPA
- Hibernate
- Maven
- Git and GitHub
- IntelliJ IDEA

## ✨ Features

### Job Seeker
- User registration and login
- Browse available jobs
- Search jobs by title and location
- View job details
- Apply for jobs
- Track application status

### Employer
- Employer registration and login
- Post new job vacancies
- Manage posted jobs
- View received applications
- View applicant details
- Accept or reject applications

### Database
- User management
- Job management
- Application management
- MySQL database integration

## 📁 Project Structure

```text
OnlineJobPortal/
├── src/
│   ├── main/
│   │   ├── java/com/jobportal/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   ├── resources/
│   │   │   └── application.properties
│   │   └── webapp/
│   │       └── WEB-INF/views/
│   └── test/
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## ⚙️ Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/padmnabhdhavale-max/OnlineJobPortal.git
```

### 2. Open the Project

Open the project in IntelliJ IDEA.

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE jobportal_db;
```

Update your MySQL username and password in `application.properties`.

### 4. Build the Project

```bash
mvnw.cmd clean package
```

### 5. Run the Application

```bash
mvnw.cmd spring-boot:run
```

### 6. Open in Browser

http://localhost:8080

## 🔮 Future Enhancements

- Resume upload
- Email notifications
- Advanced job filtering
- Admin dashboard
- Job recommendation system

## 👩‍💻 Author

**Vaishnavi Sharma**

GitHub: [OnlineJobPortal](https://github.com/padmnabhdhavale-max/OnlineJobPortal)

## 📌 Project Status

Developed as an academic project using Spring Boot, JSP and MySQL.
