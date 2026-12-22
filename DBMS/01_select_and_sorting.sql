USE college_demo;

-- a database keeps data in one place with rules
SHOW TABLES;
SELECT * FROM students;
SELECT * FROM courses;

-- select reads data from a table
SELECT * FROM students;
SELECT name, marks FROM students;

-- distinct removes repeated values
SELECT DISTINCT city FROM students;

-- where keeps only rows that match a condition
SELECT * FROM students WHERE marks > 80;

-- and means all conditions must match
-- or means at least one condition can match
SELECT * FROM students WHERE city='Pune' AND age > 20;
SELECT * FROM students WHERE city='Pune' OR marks > 90;

-- order by sorts the results
SELECT * FROM students ORDER BY marks DESC;

/* output
+------------------------+
| Tables_in_college_demo |
+------------------------+
| courses                |
| students               |
+------------------------+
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
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  2 | Ravi  | ravi@mail.com  |   22 | Delhi   |    72 |         2 |
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
|  4 | Karan | NULL           |   23 | Pune    |  NULL |      NULL |
+----+-------+----------------+------+---------+-------+-----------+
+-------+-------+
| name  | marks |
+-------+-------+
| Asha  |    85 |
| Ravi  |    72 |
| Meena |    91 |
| Karan |  NULL |
+-------+-------+
+---------+
| city    |
+---------+
| Pune    |
| Delhi   |
| Chennai |
+---------+
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
+----+-------+----------------+------+---------+-------+-----------+
+----+-------+---------------+------+------+-------+-----------+
| id | name  | email         | age  | city | marks | course_id |
+----+-------+---------------+------+------+-------+-----------+
|  1 | Asha  | asha@mail.com |   21 | Pune |    85 |         1 |
|  4 | Karan | NULL          |   23 | Pune |  NULL |      NULL |
+----+-------+---------------+------+------+-------+-----------+
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
|  4 | Karan | NULL           |   23 | Pune    |  NULL |      NULL |
+----+-------+----------------+------+---------+-------+-----------+
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  2 | Ravi  | ravi@mail.com  |   22 | Delhi   |    72 |         2 |
|  4 | Karan | NULL           |   23 | Pune    |  NULL |      NULL |
+----+-------+----------------+------+---------+-------+-----------+

*/