-- File path: database_setup.sql

-- Create the database
CREATE DATABASE IF NOT EXISTS fraud_detection_db;
USE fraud_detection_db;

-- Create the 'cases' table
CREATE TABLE IF NOT EXISTS cases (
    id INT AUTO_INCREMENT PRIMARY KEY,
    case_number VARCHAR(50) NOT NULL,
    case_details TEXT NOT NULL,
    case_status VARCHAR(50) NOT NULL
);

-- Create the 'evidence' table
CREATE TABLE IF NOT EXISTS evidence (
    id INT AUTO_INCREMENT PRIMARY KEY,
    evidence_description TEXT NOT NULL,
    case_id INT NOT NULL,
    FOREIGN KEY (case_id) REFERENCES cases(id)
);

-- Create the 'personnel' table
CREATE TABLE IF NOT EXISTS personnel (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(50) NOT NULL,
    contact_info VARCHAR(100) NOT NULL
);

-- Create the 'analysis' table
CREATE TABLE IF NOT EXISTS analysis (
    id INT AUTO_INCREMENT PRIMARY KEY,
    analysis_details TEXT NOT NULL,
    case_id INT NOT NULL,
    FOREIGN KEY (case_id) REFERENCES cases(id)
);

-- Insert some sample data into 'case' table
INSERT INTO cases (case_number, case_details, case_status)
VALUES
('C001', 'Fraudulent transaction involving bank account', 'Open'),
('C002', 'Cyber attack on company servers', 'In Progress');

-- Insert some sample data into 'personnel' table
INSERT INTO personnel (name, role, contact_info)
VALUES
('John Doe', 'Investigator', 'johndoe@frauddetect.com'),
('Jane Smith', 'Analyst', 'janesmith@frauddetect.com');

-- Insert some sample data into 'evidence' table
INSERT INTO evidence (evidence_description, case_id)
VALUES
('Transaction records of suspicious activities', 1),
('Security breach logs from server', 2);

-- Insert some sample data into 'analysis' table
INSERT INTO analysis (analysis_details, case_id)
VALUES
('Analysis of fraudulent activities shows patterns of repeated small transfers.', 1),
('Analysis of server logs indicates unauthorized access from external IPs.', 2);

-- Commit the transaction
COMMIT;
