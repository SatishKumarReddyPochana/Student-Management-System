# Student Management System (Java + JDBC + MySQL + Swing)

A desktop application to manage student records with authentication, CRUD, search, and CSV export.

## Features
- Admin Login (users table)
- Add, View, Update, Delete Students
- Search by name or course
- Export all students to CSV
- Swing GUI, JDBC connectivity

## Tech Stack
- Java (JDK 8+)
- JDBC
- MySQL (8.x)
- Swing

## Setup

1. **Create Database**
   - Open MySQL client and run:
     ```sql
     SOURCE database.sql;
     ```

2. **Configure DB Password**
   - Edit `src/DBConnection.java` and set your MySQL password:
     ```java
     private static final String PASS = "your_password";
     ```

3. **Add MySQL JDBC Driver to Classpath**
   - Download `mysql-connector-j` (8.x) JAR and add to your project libraries.

4. **Run the App**
   - Run `Main.java`
   - Login with:
     - **Username:** `admin`
     - **Password:** `admin123`

## Folder Structure
```
StudentManagementSystem/
├── src/
│   ├── Main.java
│   ├── DBConnection.java
│   ├── LoginFrame.java
│   ├── StudentFrame.java
│   ├── Student.java
│   └── StudentDAO.java
├── database.sql
└── README.md
```

## Notes
- Change default admin password after first login (update users table).
- This project is designed to be simple, readable, and portfolio-ready.
- For advanced features, consider adding pagination, multiple roles, or reporting dashboards.
