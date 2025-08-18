-- Create database and tables for Student Management System
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

-- Users table for login
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- Default admin user (change password after first login)
INSERT INTO users (username, password) VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password=VALUES(password);

-- Students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(50) NOT NULL,
    grade VARCHAR(10) NOT NULL
);

-- Sample data
INSERT INTO students (name, age, course, grade) VALUES
('Aarav Kumar', 20, 'CSE', 'A'),
('Isha Reddy', 21, 'ECE', 'B'),
('Rahul Sharma', 19, 'CSE', 'A'),
('Meera Nair', 22, 'EEE', 'C');
