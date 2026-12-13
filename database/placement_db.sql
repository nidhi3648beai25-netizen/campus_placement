CREATE DATABASE IF NOT EXISTS campus_placement_db;
USE campus_placement_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(20),
    roll_number VARCHAR(40) NOT NULL UNIQUE,
    branch VARCHAR(80) NOT NULL,
    cgpa DECIMAL(3,2) NOT NULL CHECK (cgpa BETWEEN 0 AND 10)
);

CREATE TABLE IF NOT EXISTS companies (
    company_id INT PRIMARY KEY,
    company_name VARCHAR(150) NOT NULL,
    location VARCHAR(150),
    website VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS recruiters (
    recruiter_id INT PRIMARY KEY,
    company_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    phone VARCHAR(20),
    FOREIGN KEY (company_id) REFERENCES companies(company_id)
);

CREATE TABLE IF NOT EXISTS jobs (
    job_id INT PRIMARY KEY,
    company_id INT NOT NULL,
    role VARCHAR(120) NOT NULL,
    minimum_cgpa DECIMAL(3,2) NOT NULL,
    description TEXT,
    FOREIGN KEY (company_id) REFERENCES companies(company_id)
);

CREATE TABLE IF NOT EXISTS job_applications (
    application_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    job_id INT NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (student_id, job_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (job_id) REFERENCES jobs(job_id)
);

CREATE TABLE IF NOT EXISTS interviews (
    interview_id INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT NOT NULL,
    interview_round INT NOT NULL,
    interview_date DATE NOT NULL,
    interview_time TIME,
    mode VARCHAR(30),
    FOREIGN KEY (application_id) REFERENCES job_applications(application_id)
);

CREATE TABLE IF NOT EXISTS interview_results (
    result_id INT PRIMARY KEY AUTO_INCREMENT,
    interview_id INT NOT NULL UNIQUE,
    marks DECIMAL(5,2),
    feedback TEXT,
    result VARCHAR(30),
    FOREIGN KEY (interview_id) REFERENCES interviews(interview_id)
);

CREATE TABLE IF NOT EXISTS offers (
    offer_id INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT NOT NULL UNIQUE,
    package_amount DECIMAL(10,2) NOT NULL,
    offer_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    FOREIGN KEY (application_id) REFERENCES job_applications(application_id)
);

CREATE TABLE IF NOT EXISTS placement_records (
    placement_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    company_id INT NOT NULL,
    job_id INT NOT NULL,
    package_amount DECIMAL(10,2) NOT NULL,
    placed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (company_id) REFERENCES companies(company_id),
    FOREIGN KEY (job_id) REFERENCES jobs(job_id)
);
