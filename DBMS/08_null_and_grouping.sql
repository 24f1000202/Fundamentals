USE college_demo;

-- null means the value is missing or unknown
-- use is null instead of equal to null
SELECT name FROM students WHERE marks IS NULL;
SELECT name FROM students WHERE marks IS NOT NULL;

-- group by gives one result for each group
SELECT city, COUNT(*) AS total FROM students GROUP BY city;

-- having filters grouped results
-- count sum avg min and max are common functions
SELECT COUNT(*), SUM(marks), AVG(marks), MIN(marks), MAX(marks) FROM students;
SELECT city, COUNT(*) AS total FROM students GROUP BY city HAVING COUNT(*) > 1;

-- null functions replace a missing value with a useful value
SELECT name, IFNULL(marks,0), COALESCE(email,'not given') FROM students;

/* output
+-------+
| name  |
+-------+
| Karan |
+-------+
+-------+
| name  |
+-------+
| Asha  |
| Ravi  |
| Meena |
+-------+
+---------+-------+
| city    | total |
+---------+-------+
| Pune    |     2 |
| Delhi   |     1 |
| Chennai |     1 |
+---------+-------+
+----------+------------+------------+------------+------------+
| COUNT(*) | SUM(marks) | AVG(marks) | MIN(marks) | MAX(marks) |
+----------+------------+------------+------------+------------+
|        4 |        248 |    82.6667 |         72 |         91 |
+----------+------------+------------+------------+------------+
+------+-------+
| city | total |
+------+-------+
| Pune |     2 |
+------+-------+
+-------+-----------------+-----------------------------+
| name  | IFNULL(marks,0) | COALESCE(email,'not given') |
+-------+-----------------+-----------------------------+
| Asha  |              85 | asha@mail.com               |
| Ravi  |              72 | ravi@mail.com               |
| Meena |              91 | meena@mail.com              |
| Karan |               0 | not given                   |
+-------+-----------------+-----------------------------+

*/