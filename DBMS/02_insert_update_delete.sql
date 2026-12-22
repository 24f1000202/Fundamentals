USE college_demo;

-- insert into adds a row
-- the last line removes the demo row
INSERT INTO students (name, age) VALUES ('Temp', 19);
SELECT * FROM students;
DELETE FROM students WHERE name='Temp';


-- update changes rows
-- without where every row changes
UPDATE students SET marks = 75 WHERE name='Ravi';
SELECT name, marks FROM students;

-- delete removes rows
-- without where every row is removed
INSERT INTO students (name, age) VALUES ('Temp', 19);
SELECT name FROM students;
DELETE FROM students WHERE name='Temp';
SELECT name FROM students;

/* output
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  2 | Ravi  | ravi@mail.com  |   22 | Delhi   |    72 |         2 |
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
|  4 | Karan | NULL           |   23 | Pune    |  NULL |      NULL |
|  5 | Temp  | NULL           |   19 | Delhi   |  NULL |      NULL |
+----+-------+----------------+------+---------+-------+-----------+
+-------+-------+
| name  | marks |
+-------+-------+
| Asha  |    85 |
| Ravi  |    75 |
| Meena |    91 |
| Karan |  NULL |
+-------+-------+
+-------+
| name  |
+-------+
| Asha  |
| Ravi  |
| Meena |
| Karan |
| Temp  |
+-------+
+-------+
| name  |
+-------+
| Asha  |
| Ravi  |
| Meena |
| Karan |
+-------+
*/
