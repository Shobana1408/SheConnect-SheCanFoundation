-- SheConnect Database
-- Project: She Can Foundation Support & Volunteer Portal

CREATE DATABASE IF NOT EXISTS sheconnect_db;

USE sheconnect_db;

-- ---------------------------------------
-- Table: admin
-- Stores admin login details
-- ---------------------------------------

CREATE TABLE IF NOT EXISTS admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Default admin account
INSERT INTO admin (username, password)
VALUES ('admin', 'admin123');

-- ---------------------------------------
-- Table: support_requests
-- Stores user-submitted support/volunteer requests
-- ---------------------------------------

CREATE TABLE IF NOT EXISTS support_requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    reference_id VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    category VARCHAR(50) NOT NULL,
    message TEXT NOT NULL,
    status VARCHAR(20) DEFAULT 'Pending',
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ---------------------------------------
-- Sample data for testing
-- Optional: You can remove this before final submission
-- ---------------------------------------

INSERT INTO support_requests 
(reference_id, name, email, phone, category, message, status)
VALUES
('SCF2026001', 'Ananya Sharma', 'ananya@example.com', '9876543210', 'Volunteer Request', 'I would like to volunteer for women empowerment programs.', 'Pending'),

('SCF2026002', 'Riya Mehta', 'riya@example.com', '9876501234', 'Mentorship Support', 'I need guidance for career development and skill improvement.', 'Reviewed'),

('SCF2026003', 'Priya Nair', 'priya@example.com', '9876512345', 'Donation Inquiry', 'I want to know how I can contribute to the foundation.', 'Resolved');