USE college_demo;

-- joins combine related rows using a shared column
SELECT s.name, c.course_name FROM students s
INNER JOIN courses c ON s.course_id = c.course_id;

-- inner join shows only rows that match in both tables
SELECT s.name, c.course_name FROM students s
INNER JOIN courses c ON s.course_id = c.course_id;

-- left join shows all students
-- it shows null when a student has no course
SELECT s.name, c.course_name FROM students s
LEFT JOIN courses c ON s.course_id = c.course_id;

-- right join shows all courses
-- it shows null when a course has no student
SELECT s.name, c.course_name FROM students s
RIGHT JOIN courses c ON s.course_id = c.course_id;

-- mysql does not have full join
-- left join union right join gives the same result
SELECT s.name, c.course_name FROM students s
LEFT JOIN courses c ON s.course_id = c.course_id
UNION
SELECT s.name, c.course_name FROM students s
RIGHT JOIN courses c ON s.course_id = c.course_id;

-- union stacks two results and removes duplicates
SELECT name AS item FROM students
UNION
SELECT course_name FROM courses;


/* output
+-------+-------------+
| name  | course_name |
+-------+-------------+
| Asha  | Java        |
| Meena | Java        |
| Ravi  | Python      |
+-------+-------------+
+-------+-------------+
| name  | course_name |
+-------+-------------+
| Asha  | Java        |
| Meena | Java        |
| Ravi  | Python      |
+-------+-------------+
+-------+-------------+
| name  | course_name |
+-------+-------------+
| Asha  | Java        |
| Ravi  | Python      |
| Meena | Java        |
| Karan | NULL        |
+-------+-------------+
+-------+-------------+
| name  | course_name |
+-------+-------------+
| NULL  | Cloud       |
| Asha  | Java        |
| Meena | Java        |
| Ravi  | Python      |
+-------+-------------+
+-------+-------------+
| name  | course_name |
+-------+-------------+
| Asha  | Java        |
| Ravi  | Python      |
| Meena | Java        |
| Karan | NULL        |
| NULL  | Cloud       |
+-------+-------------+
+--------+
| item   |
+--------+
| Asha   |
| Ravi   |
| Meena  |
| Karan  |
| Cloud  |
| Java   |
| Python |
+--------+
*/