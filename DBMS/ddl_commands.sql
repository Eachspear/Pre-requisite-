-- CREATE DATABASE
CREATE DATABASE college_db;

-- CREATE TABLE with constraints
CREATE TABLE department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL UNIQUE
);

-- ALTER TABLE
ALTER TABLE department ADD location VARCHAR(50);

-- CHECK constraint
CREATE TABLE marks (
    score INT CHECK (score >= 0)
);

-- DEFAULT constraint
CREATE TABLE attendance (
    status VARCHAR(10) DEFAULT 'Present'
);

-- AUTO INCREMENT
CREATE TABLE employee (
    emp_id INT AUTO_INCREMENT PRIMARY KEY,
    emp_name VARCHAR(50)
);

-- CREATE INDEX
CREATE INDEX idx_student_name ON student(name);

-- VIEW
CREATE VIEW student_view AS
SELECT name, age FROM student;

-- SELECT INTO (MySQL style)
CREATE TABLE student_backup AS
SELECT * FROM student;

-- DROP
DROP TABLE IF EXISTS temp_table;

-- TRUNCATE
TRUNCATE TABLE student_backup;
