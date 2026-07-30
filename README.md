# Student Management System (Java & JDBC)

**Student Name:** Manav  
**Student ID:** 500126508  
**Course:** Object-Oriented Programming with Java and Database Connectivity  

---

## 📌 Project Overview
A menu-driven console application built using **Java (JDK 17+)** and **MySQL (JDBC Driver)** to perform full CRUD operations on student records with automatic percentage and grade calculation.

---

## 🛠️ Tech Stack & OOP Concepts
- **Core Technology:** Java 17+, JDBC Driver (`com.mysql.cj.jdbc.Driver`), MySQL Server 8.0+
- **Encapsulation:** Private domain attributes with public getters/setters in `Student.java`
- **Constructors:** Default `Student()` & parameterized constructors
- **Method Overloading:** Overloaded `calculatePercentage()` methods
- **DAO Pattern:** Separated data access layer (`StudentRepository.java`) from CLI interface (`StudentPortal.java`)
- **Exception Safety:** Clean handling of `InputMismatchException` & `SQLException`

---

## 📁 Repository Structure
```
StudentManagementSystem/
│
├── Student.java           # Model class (Encapsulation, Constructors, Overloading)
├── DatabaseManager.java   # MySQL JDBC Connection handler
├── StudentRepository.java  # Data Access Object (DAO) for CRUD queries
├── StudentPortal.java     # CLI Menu-driven portal main application
├── studentdb.sql          # MySQL database schema setup script
├── README.md              # Project documentation
├── Report.pdf             # 5-page submission PDF report
├── Report.docx            # Editable MS Word submission report
└── images/                # High-resolution execution screenshots
```

---

## ⚙️ Database Schema (`studentdb.sql`)
```sql
CREATE TABLE student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    course VARCHAR(50),
    semester INT,
    marks1 INT,
    marks2 INT,
    marks3 INT,
    percentage DECIMAL(5,2),
    grade VARCHAR(5)
);
```

---

## 🚀 Setup & Execution Guide

### 1. Database Setup
Execute `studentdb.sql` in MySQL Workbench or terminal:
```bash
mysql -u root -p < studentdb.sql
```

### 2. Compile Java Source Files
```bash
javac Student.java DatabaseManager.java StudentRepository.java StudentPortal.java
```

### 3. Run Application
```bash
java -cp ".;mysql-connector-j-8.0.33.jar" StudentPortal
```

---

## 📷 Output Screenshots
The `images/` directory contains complete execution screenshots for:
- Database & Table Creation
- JDBC Driver Connection Success
- Insert Student Record
- View All Students
- Search Student by ID
- Update Student & Recalculate Result
- Delete Student Record
- Show Percentage & Grade Summary
