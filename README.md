Student Management System – Java & MySQL

This is a simple, beginner-friendly Student Management System built using Java, JDBC, and MySQL.
It runs in the console and allows an admin to manage student records easily.
The project follows clean structure, proper OOP concepts, and real database connectivity — perfect for learning and for resumes.

What This Project Can Do

Secure Admin Login

Add a new student

Update student info

Delete existing records

View all students in the system

Well-organized layered structure
  Student.java → Student model
  StudentService.java → All student operations
  AdminService.java → Login & admin tasks
  DBConnection.java → Connects Java ↔ MySQL
  Main.java → Runs the whole system

Tech Used

Java (JDK 21)

MySQL Database

JDBC (MySQL Connector/J)

Eclipse IDE

Git & GitHub

Folder Structure (Simple View)
StudentManagementSystem/
│── src/
│   └── StudentManagement/
│       ├── Main.java
│       ├── DBConnection.java
│       ├── Student.java
│       ├── AdminService.java
│       ├── StudentService.java
│       └── module-info.java
│
│── out/              # compiled Java classes
│── mysql-connector.jar
│── README.md

Setting Up the Database
1️. Create the database
CREATE DATABASE student_db;
USE student_db;

2️. Create the table
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT,
    grade VARCHAR(20)
);

3️. Add your MySQL username & password

In DBConnection.java:

private static final String URL =
"jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

private static final String USER = "root";           // your username
private static final String PASSWORD = "your_password"; // your MySQL password

How to Run the Project
Run using CMD
javac -d out -cp "path-to-mysql-connector.jar" src/StudentManagement/*.java

java -cp "out;path-to-mysql-connector.jar" StudentManagement.Main

Run using Eclipse

Import the project

Add the MySQL connector JAR to Referenced Libraries

Right-click Main.java → Run As → Java Application
