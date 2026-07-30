========================================================================
                     STUDENT MANAGEMENT SYSTEM
               Java Programming Assessment Project
========================================================================

Student Name : Manav
Student ID   : 500126508
Course       : Object-Oriented Programming with Java & JDBC
System OS    : Windows 10/11

------------------------------------------------------------------------
1. PROJECT OVERVIEW
------------------------------------------------------------------------
This project is a complete Menu-Driven Student Management System written
in Java and integrated with MySQL using JDBC. It provides CRUD operations
(Create, Read, Update, Delete) along with automatic calculation of 
Student Percentage and Grade based on subject marks.

------------------------------------------------------------------------
2. FILE STRUCTURE
------------------------------------------------------------------------
StudentManagementSystem/
│
├── Student.java           : Model class with encapsulation & OOP logic
├── DatabaseManager.java   : JDBC MySQL connection manager
├── StudentRepository.java  : Data Access Object (DAO) for MySQL CRUD ops
├── StudentPortal.java     : Menu-driven application entry point
├── studentdb.sql          : MySQL database setup script
├── README.txt             : Project execution guide
├── images/                : Output execution screenshots
└── Report.pdf             : Comprehensive 5-page submission report

------------------------------------------------------------------------
3. PREREQUISITES & SOFTWARE REQUIREMENTS
------------------------------------------------------------------------
- Java Development Kit (JDK 17 or later)
- MySQL Server (v8.0+ recommended)
- MySQL Connector/J JDBC Driver (mysql-connector-j-8.x.x.jar)
- IDE (VS Code, IntelliJ IDEA, or Eclipse) / Command Prompt

------------------------------------------------------------------------
4. DATABASE SETUP INSTRUCTIONS
------------------------------------------------------------------------
1. Start your MySQL Server (e.g. via MySQL Command Line Client or MySQL Workbench).
2. Login to MySQL:
   mysql -u root -p
3. Execute the SQL script:
   mysql> SOURCE C:/path/to/StudentManagementSystem/studentdb.sql;
   OR copy-paste the contents of `studentdb.sql` into MySQL Workbench.

------------------------------------------------------------------------
5. COMPILATION & EXECUTION INSTRUCTION
------------------------------------------------------------------------
1. Open Command Prompt / Terminal inside the project folder:
   cd C:\Users\Manav\.gemini\antigravity-ide\scratch\StudentManagementSystem

2. Compile all Java files:
   javac Student.java DatabaseManager.java StudentRepository.java StudentPortal.java

3. Run the application (ensure mysql-connector-j jar is added to classpath):
   Windows Command Prompt:
   java -cp ".;mysql-connector-j-8.0.33.jar" StudentPortal

   (Note: Adjust the driver filename according to your downloaded connector JAR version).

------------------------------------------------------------------------
6. MENU OPTIONS EXPLAINED
------------------------------------------------------------------------
1. Add Student            - Inserts new student record with ID, Name, Course, Marks.
2. View All Students      - Lists all student records formatted nicely.
3. Search Student         - Finds student by ID and prints full result profile.
4. Update Student         - Modifies existing record and recalculates Grade/Percentage.
5. Delete Student         - Removes student record by ID.
6. Show Percentage & Grade- Computes and displays student's aggregate result.
7. Exit                   - Terminates application execution.

========================================================================
