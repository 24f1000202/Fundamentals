-- run this setup first

DROP DATABASE IF EXISTS college_demo;
CREATE DATABASE college_demo;
USE college_demo;

CREATE TABLE courses (course_id INT PRIMARY KEY, course_name VARCHAR(50) NOT NULL UNIQUE);
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(80) UNIQUE,
    age INT CHECK (age >= 17),
    city VARCHAR(40) DEFAULT 'Delhi',
    marks INT,
    course_id INT,
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO courses VALUES (1,'Java'), (2,'Python'), (3,'Cloud');
INSERT INTO students (name,email,age,city,marks,course_id) VALUES
('Asha','asha@mail.com',21,'Pune',85,1),
('Ravi','ravi@mail.com',22,'Delhi',72,2),
('Meena','meena@mail.com',20,'Chennai',91,1),
('Karan',NULL,23,'Pune',NULL,NULL);
 
 --to check if the database and tables are created properly
select * from students; 
select * from courses;

/* output
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  2 | Ravi  | ravi@mail.com  |   22 | Delhi   |    72 |         2 |
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
|  4 | Karan | NULL           |   23 | Pune    |  NULL |      NULL |
+----+-------+----------------+------+---------+-------+-----------+
+-----------+-------------+
| course_id | course_name |
+-----------+-------------+
|         3 | Cloud       |
|         1 | Java        |
|         2 | Python      |
+-----------+-------------+
*/
