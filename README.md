# Employee Management System

A console-based Employee Management System developed using **Core Java, JDBC, and MySQL**. This project allows users to manage employee records through CRUD operations.

## 🚀 Features

- Add New Employee
- View All Employees
- Search Employee by ID
- Update Employee Details
- Delete Employee Records
- MySQL Database Connectivity using JDBC
- PreparedStatement for database operations

## 🛠️ Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J
- Git & GitHub

## 📂 Project Structure

```text
EmployeeManagementSystem/
│
├── src/
│   └── EmployeeManagementSystem/
│       ├── DBConnection.java
│       ├── Employee.java
│       ├── EmployeeDAO.java
│       ├── EmployeeManagementSystem.java
│       └── TestConnection.java
│
├── lib/
│   └── mysql-connector-j-26.10.0.jar
│
├── bin/
├── .gitignore
└── README.md
```

## 🗄️ Database Setup

Create the database and employees table using MySQL:

```sql
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    salary DOUBLE
);
```

## ⚙️ How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/Navyasridurga/Employee-Management-System-Java.git
```

### 2. Navigate to Project Folder

```bash
cd Employee-Management-System-Java
```

### 3. Configure Database Password

Set your MySQL root password as an environment variable in PowerShell:

```powershell
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

### 4. Compile Java Files

```powershell
javac -cp ".;lib\mysql-connector-j-26.10.0.jar" -d bin src\EmployeeManagementSystem\*.java
```

### 5. Run the Application

```powershell
java -cp ".;bin;lib\mysql-connector-j-26.10.0.jar" EmployeeManagementSystem.EmployeeManagementSystem
```

## 📋 Application Menu

```text
===== EMPLOYEE MANAGEMENT SYSTEM =====

1. Add Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Exit
```

## 🎯 Learning Outcomes

- Understanding Object-Oriented Programming in Java
- Implementing CRUD operations
- Connecting Java applications with MySQL using JDBC
- Using PreparedStatement for SQL queries
- Organizing Java projects using packages and classes

## 👩‍💻 Author

**Navya Sri Durga**

[GitHub Profile](https://github.com/Navyasridurga)

---

⭐ If you find this project useful, consider giving it a star!
