CREATE DATABASE IF NOT EXISTS university_db;
USE university_db;

CREATE TABLE IF NOT EXISTS programs (
    program_id INT PRIMARY KEY AUTO_INCREMENT,
    program_name VARCHAR(100) NOT NULL,
    required_units INT NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    registration_number VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    program_id INT NOT NULL,
    CONSTRAINT fk_student_program
        FOREIGN KEY (program_id) REFERENCES programs(program_id)
);

INSERT INTO programs (program_name, required_units) VALUES
    ('Computer Science', 120),
    ('Information Technology', 120),
    ('Software Engineering', 120)
ON DUPLICATE KEY UPDATE program_name = VALUES(program_name);
