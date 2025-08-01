CREATE DATABASE IF NOT EXISTS emergency_alert_system;
USE emergency_alert_system;

CREATE TABLE contacts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    phone VARCHAR(15),
    relationship VARCHAR(50)
);

CREATE TABLE alerts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    location VARCHAR(255),
    message TEXT,
    alert_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);