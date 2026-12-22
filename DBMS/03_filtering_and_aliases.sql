USE college_demo;

-- sql injection happens when user text becomes sql
-- this input makes the condition match every row
-- use a prepared statement to stop it
SELECT * FROM students WHERE name = '' OR '1'='1';

-- sql server uses select top
-- mysql uses limit
SELECT * FROM students ORDER BY marks DESC LIMIT 2;

-- like searches text using a pattern
SELECT * FROM students WHERE name LIKE 'A%';

-- percent matches any number of characters
-- underscore matches exactly one character
SELECT * FROM students WHERE name LIKE '%a';
SELECT * FROM students WHERE name LIKE '_a%';

-- in matches a value from a list
SELECT * FROM students WHERE city IN ('Pune','Delhi');

-- between matches a range including both ends
SELECT * FROM students WHERE marks BETWEEN 70 AND 90;

-- aliases give columns or tables short temporary names
SELECT s.name AS student_name, s.marks AS score FROM students AS s;

/* output
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  2 | Ravi  | ravi@mail.com  |   22 | Delhi   |    75 |         2 |
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
|  4 | Karan | NULL           |   23 | Pune    |  NULL |      NULL |
+----+-------+----------------+------+---------+-------+-----------+
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
+----+-------+----------------+------+---------+-------+-----------+
+----+------+---------------+------+------+-------+-----------+
| id | name | email         | age  | city | marks | course_id |
+----+------+---------------+------+------+-------+-----------+
|  1 | Asha | asha@mail.com |   21 | Pune |    85 |         1 |
+----+------+---------------+------+------+-------+-----------+
+----+-------+----------------+------+---------+-------+-----------+
| id | name  | email          | age  | city    | marks | course_id |
+----+-------+----------------+------+---------+-------+-----------+
|  1 | Asha  | asha@mail.com  |   21 | Pune    |    85 |         1 |
|  3 | Meena | meena@mail.com |   20 | Chennai |    91 |         1 |
+----+-------+----------------+------+---------+-------+-----------+
+----+-------+---------------+------+-------+-------+-----------+
| id | name  | email         | age  | city  | marks | course_id |
+----+-------+---------------+------+-------+-------+-----------+
|  2 | Ravi  | ravi@mail.com |   22 | Delhi |    75 |         2 |
|  4 | Karan | NULL          |   23 | Pune  |  NULL |      NULL |
+----+-------+---------------+------+-------+-------+-----------+
+----+-------+---------------+------+-------+-------+-----------+
| id | name  | email         | age  | city  | marks | course_id |
+----+-------+---------------+------+-------+-------+-----------+
|  1 | Asha  | asha@mail.com |   21 | Pune  |    85 |         1 |
|  2 | Ravi  | ravi@mail.com |   22 | Delhi |    75 |         2 |
|  4 | Karan | NULL          |   23 | Pune  |  NULL |      NULL |
+----+-------+---------------+------+-------+-------+-----------+
+----+------+---------------+------+-------+-------+-----------+
| id | name | email         | age  | city  | marks | course_id |
+----+------+---------------+------+-------+-------+-----------+
|  1 | Asha | asha@mail.com |   21 | Pune  |    85 |         1 |
|  2 | Ravi | ravi@mail.com |   22 | Delhi |    75 |         2 |
+----+------+---------------+------+-------+-------+-----------+
+--------------+-------+
| student_name | score |
+--------------+-------+
| Asha         |    85 |
| Ravi         |    75 |
| Meena        |    91 |
| Karan        |  NULL |
+--------------+-------+
*/