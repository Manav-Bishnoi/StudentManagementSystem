-- ===================================================
-- Student Management System Database Setup Script
-- Database: studentdb
-- ===================================================

DROP DATABASE IF EXISTS studentdb;

CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE student(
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

INSERT INTO student
VALUES
(101, 'Manav', 'Computer Science', 3, 88, 92, 84, 88.00, 'A'),
(102, 'Aarav', 'Cyber Security', 2, 75, 80, 79, 78.00, 'B'),
(103, 'Kunal', 'Artificial Intelligence', 4, 95, 96, 93, 94.67, 'A+');

-- Verification query
SELECT * FROM student;
