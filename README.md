# Java JDBC Connection with MySQL

## 🚀 Features

* Connect Java to MySQL using JDBC
* Create a database connection
* Insert records into a MySQL table
* Retrieve records using `SELECT`
* Use `Statement` and `PreparedStatement`
* Read query results using `ResultSet`
* Close database resources properly

---

## 🛠️ Technologies Used

* Java
* JDBC (Java Database Connectivity)
* MySQL
* MySQL Connector/J
* VS Code

---

## 📂 Project Structure

```text
JDBC_Demo/
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar
│
├── src/
│   └── Main.java
│
├── .gitignore
└── README.md
```

---

## ⚙️ Prerequisites

Before running this project, make sure you have:

* Java JDK installed
* MySQL Server installed and running
* MySQL Workbench (optional but recommended)
* VS Code with Java Extension Pack
* MySQL Connector/J (`mysql-connector-j-9.7.0.jar`)

---

## 🗄️ Database Setup

Create the database:

```sql
CREATE DATABASE java_jdbc;
```

Use the database:

```sql
USE java_jdbc;
```

Create the table:

```sql
CREATE TABLE student (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    age INT
);
```

---

## ▶️ How to Run

1. Clone the repository.
2. Open the project in VS Code.
3. Add the MySQL Connector/J JAR to **Referenced Libraries**.
4. Update the database credentials in `Main.java`:

```java
String url = "jdbc:mysql://localhost:3306/java_jdbc";
String username = "root";
String password = "YOUR_PASSWORD";
```

5. Run the Java program.

If the connection is successful, you should see:

```text
Connection Successful!
```

---

## 📖 JDBC Concepts Covered

* JDBC Architecture
* DriverManager
* Connection
* Statement
* PreparedStatement
* executeUpdate()
* executeQuery()
* ResultSet
* INSERT
* SELECT

---


