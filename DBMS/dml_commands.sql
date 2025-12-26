-- Insert record
INSERT INTO student VALUES (2, 'Rahul', 21);

-- Update record
UPDATE student SET age = 22 WHERE id = 2;

-- Delete record
DELETE FROM student WHERE id = 2;

-- Select records
SELECT * FROM student;

-- DISTINCT
SELECT DISTINCT age FROM student;

-- WHERE with AND / OR
SELECT * FROM student WHERE age > 18 AND name = 'Amit';
SELECT * FROM student WHERE age = 20 OR age = 21;

-- LIKE & WILDCARDS
SELECT * FROM student WHERE name LIKE 'A%';
SELECT * FROM student WHERE name LIKE '%t';

-- IN
SELECT * FROM student WHERE age IN (20, 21, 22);

-- BETWEEN
SELECT * FROM student WHERE age BETWEEN 18 AND 25;

-- ALIAS
SELECT name AS student_name FROM student;

-- ORDER BY
SELECT * FROM student ORDER BY age DESC;

-- SELECT TOP (MySQL equivalent using LIMIT)
SELECT * FROM student LIMIT 2;

-- INSERT INTO
INSERT INTO student VALUES (5, 'Neha', 23);

-- UPDATE
UPDATE student SET age = 24 WHERE id = 5;

-- DELETE
DELETE FROM student WHERE id = 5;

-- INSERT INTO SELECT
INSERT INTO student(id, name, age)
SELECT id + 10, name, age FROM student;

-- NULL FUNCTIONS
SELECT * FROM student WHERE age IS NULL;
SELECT * FROM student WHERE age IS NOT NULL;

-- GROUP BY
SELECT age, COUNT(*) FROM student GROUP BY age;

-- HAVING
SELECT age, COUNT(*) FROM student
GROUP BY age
HAVING COUNT(*) > 1;

