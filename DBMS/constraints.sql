CREATE TABLE course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(50) NOT NULL,
    dept_id INT,
    UNIQUE(course_name),
    FOREIGN KEY (dept_id) REFERENCES department(dept_id)
);
