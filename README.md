# Emergency Alert System 🚨

A console-based Java application that allows users to send emergency alerts and manage trusted contacts.

## 🛠️ Tech Stack
- Java
- MySQL
- JDBC

## 📋 Features
- Log emergency alerts with location and message
- Add & view emergency contacts
- Stores data in MySQL database

## 🧱 Setup
1. Import the `emergency_alert_schema.sql` into MySQL
2. Update DB credentials in `DBConnection.java`
3. Compile & run using:
```bash
javac src/*.java
java src.Main
```