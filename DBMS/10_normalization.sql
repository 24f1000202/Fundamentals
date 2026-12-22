USE college_demo;

-- normalization splits tables to remove repeated data
-- unnormalised table has students courses and teachers together
-- first normal form keeps one value in each cell
-- second normal form avoids partial key dependencies
-- third normal form avoids dependencies between non key columns
-- these tables show the final third normal form design

DROP TABLE IF EXISTS n_enrolment, n_course, n_student, n_teacher;
CREATE TABLE n_student (student_id INT PRIMARY KEY, student_name VARCHAR(50));
CREATE TABLE n_teacher (teacher_id INT PRIMARY KEY, teacher_name VARCHAR(50));
CREATE TABLE n_course (course_id INT PRIMARY KEY, course_name VARCHAR(50),
    teacher_id INT, FOREIGN KEY (teacher_id) REFERENCES n_teacher(teacher_id));
CREATE TABLE n_enrolment (student_id INT, course_id INT,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES n_student(student_id),
    FOREIGN KEY (course_id) REFERENCES n_course(course_id));
SHOW TABLES LIKE 'n\_%';


/* output
+-------------------------------+
| Tables_in_college_demo (n\_%) |
+-------------------------------+
| n_course                      |
| n_enrolment                   |
| n_student                     |
| n_teacher                     |
+-------------------------------+
*/