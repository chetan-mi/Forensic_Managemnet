# Forensic Management System

A Java application for managing forensic cases, evidence, personnel, and lab analysis.

## Features
- Case management (create, view, update, delete)
- Evidence tracking (collection, storage, status)
- Personnel management
- Lab analysis tracking
- Database integration (MySQL)

## Requirements
- Java JDK 8 or later
- MySQL Server
- MySQL Connector/J (included in lib folder)

## Setup
1. Create the database by running the SQL scripts in `database_setup.sql`
2. Update the database connection details in `DBUtil.java`
3. Add MySQL Connector/J to your project's build path

## Running the Application
Run the `MainWindow` class as the main entry point.

## Project Structure
- `model/`: Data model classes
- `dao/`: Data Access Objects (database operations)
- `service/`: Business logic layer
- `ui/`: User interface components
- `util/`: Utility classes

## License
This project is for educational purposes.