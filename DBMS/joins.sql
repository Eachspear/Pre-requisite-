-- INNER JOIN
SELECT s.id, s.name, c.course_name
FROM student s
INNER JOIN course c
ON s.id = c.course_id;



-- LEFT JOIN (LEFT OUTER JOIN)
SELECT s.id, s.name, c.course_name
FROM student s
LEFT JOIN course c
ON s.id = c.course_id;



-- RIGHT JOIN (RIGHT OUTER JOIN)
SELECT s.id, s.name, c.course_name
FROM student s
RIGHT JOIN course c
ON s.id = c.course_id;



-- FULL JOIN (FULL OUTER JOIN)
SELECT s.id, s.name, c.course_name
FROM student s
LEFT JOIN course c
ON s.id = c.course_id

UNION

SELECT s.id, s.name, c.course_name
FROM student s
RIGHT JOIN course c
ON s.id = c.course_id;



-- CROSS JOIN

SELECT s.id, s.name, c.course_name
FROM student s
CROSS JOIN course c;



-- SELF JOIN
SELECT s1.id, s1.name, s2.name AS compared_student
FROM student s1
INNER JOIN student s2
ON s1.id <> s2.id;
