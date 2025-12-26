DELIMITER //

CREATE PROCEDURE addStudent(
    IN p_id INT,
    IN p_name VARCHAR(50),
    IN p_age INT
)
BEGIN
    INSERT INTO student(id, name, age)
    VALUES (p_id, p_name, p_age);
END //

DELIMITER ;

DELIMITER //

CREATE PROCEDURE getAllStudents()
BEGIN
    SELECT * FROM student;
END //

DELIMITER ;


DELIMITER //

CREATE PROCEDURE updateStudentAge(
    IN p_id INT,
    IN p_new_age INT
)
BEGIN
    UPDATE student
    SET age = p_new_age
    WHERE id = p_id;
END //

DELIMITER ;


DELIMITER //

CREATE PROCEDURE checkAdultStatus(
    IN p_id INT
)
BEGIN
    DECLARE student_age INT;

    SELECT age INTO student_age
    FROM student
    WHERE id = p_id;

    IF student_age >= 18 THEN
        SELECT 'Student is an adult' AS status;
    ELSE
        SELECT 'Student is a minor' AS status;
    END IF;
END //

DELIMITER ;
