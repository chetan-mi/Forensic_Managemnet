Forensic Management System

A complete Java-based Forensic Case Management System designed for digitizing and streamlining forensic workflows.
This project includes a Desktop Application, a Web Application, and a MySQL database for securely managing cases, evidence, personnel, and forensic lab analyses.

📌 Project Overview

The Forensic Management System (FMS) is a full-featured platform that helps investigative agencies manage forensic operations efficiently.
It supports case creation, evidence logging, personnel tracking, laboratory analysis updating, and secure database integration.

This system is built with:

Java Servlets + JSP (Web Application)

Java Swing (Desktop Application)

MySQL Database

MVC Architecture

DAO Pattern + JDBC

📁 Project Structure
ForensicManegmentSystem/
│
├── desktop_app/         # Java Swing application
│   ├── dao/
│   ├── model/
│   ├── service/
│   ├── ui/
│   └── util/
│
├── web_app/             # Java JSP & Servlet-based web application
│   ├── src/
│   │   ├── controllers/
│   │   ├── dao/
│   │   ├── model/
│   │   └── util/
│   └── WebContent/
│       ├── jsp/
│       └── WEB-INF/
│
├── database_setup.sql   # Database schema + sample data
└── README.md

✨ Key Features
🔹 Case Management

Add, update, view, and delete forensic cases

Track case details, category, status, officer details

🔹 Evidence Management

Store evidence information linked to cases

Track handling status and storage locations

🔹 Personnel Management

Maintain details of forensic staff and investigators

🔹 Lab Analysis Module

Log chemical, digital, and physical forensic examination results

🔹 Centralized Database

All data is stored in MySQL with secure CRUD operations using JDBC

🔹 Dual Applications

Desktop App: Fast offline operations for laboratories

Web App: Browser-based interface using Servlets & JSP

🛠️ Technologies Used
Area	Technologies
Backend	Java, Servlets, JDBC
Frontend	JSP, HTML, CSS
Desktop UI	Java Swing
Database	MySQL
Architecture	MVC, DAO Pattern
Build Tools	Java IDE (IntelliJ/Eclipse/NetBeans)
🗄️ Database Setup

Install MySQL Server

Create a database:

CREATE DATABASE forensic_db;


Import the SQL file:

database_setup.sql


Update DB credentials in:

desktop_app/.../util/DBUtil.java

web_app/.../util/DBConnection.java

▶️ Running the Desktop Application

Open the desktop_app folder in your IDE

Ensure MySQL Connector/J JAR is added to classpath

Run:

ui/MainWindow.java

🌐 Running the Web Application

Import web_app into any Java EE IDE

Configure Apache Tomcat (8+ preferred)

Deploy the project

Access in browser:

http://localhost:8080/ForensicManagementSystem/


🚀 Future Enhancements

Role-based authentication (admin/officer/analyst)

Evidence chain-of-custody automation

Cloud-based storage

PDF report generation

AI-based forensic analysis suggestions

📄 License

This project is intended for learning and academic purposes.
