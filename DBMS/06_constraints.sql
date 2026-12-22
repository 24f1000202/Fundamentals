USE college_demo;

-- constraints are rules that block wrong data
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (id INT PRIMARY KEY, name VARCHAR(30) NOT NULL, email VARCHAR(50) UNIQUE);
DESCRIBE t_user;

-- not null means a value is required
DROP TABLE IF EXISTS t_nn;
CREATE TABLE t_nn (name VARCHAR(30) NOT NULL);
INSERT INTO t_nn VALUES ('Asha');
-- this insert would cause an error
SELECT * FROM t_nn;

-- unique means repeated values are not allowed
DROP TABLE IF EXISTS t_un;
CREATE TABLE t_un (email VARCHAR(50) UNIQUE);
INSERT INTO t_un VALUES ('a@mail.com');
-- this insert would cause an error
SELECT * FROM t_un;

-- primary key gives each row a unique id
DROP TABLE IF EXISTS t_pk;
CREATE TABLE t_pk (id INT PRIMARY KEY, name VARCHAR(30));
INSERT INTO t_pk VALUES (1,'Asha');
-- this insert would cause an error
SELECT * FROM t_pk;

-- foreign key means the value must exist in another table
DROP TABLE IF EXISTS t_fk;
CREATE TABLE t_fk (id INT, course_id INT, FOREIGN KEY (course_id) REFERENCES courses(course_id));
INSERT INTO t_fk VALUES (1,1);
-- this insert would cause an error
SELECT * FROM t_fk;

-- check makes sure each row follows a condition
DROP TABLE IF EXISTS t_ck;
CREATE TABLE t_ck (age INT CHECK (age >= 18));
INSERT INTO t_ck VALUES (20);
-- this insert would cause an error
SELECT * FROM t_ck;

-- default provides a value when none is given
DROP TABLE IF EXISTS t_df;
CREATE TABLE t_df (id INT, city VARCHAR(30) DEFAULT 'Delhi');
INSERT INTO t_df (id) VALUES (1);
SELECT * FROM t_df;

-- auto increment lets the database make the next number
DROP TABLE IF EXISTS t_ai;
CREATE TABLE t_ai (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(30));
INSERT INTO t_ai (name) VALUES ('Asha'), ('Ravi');
SELECT * FROM t_ai;


/* output
+-------+-------------+------+-----+---------+-------+
| Field | Type        | Null | Key | Default | Extra |
+-------+-------------+------+-----+---------+-------+
| id    | int         | NO   | PRI | NULL    |       |
| name  | varchar(30) | NO   |     | NULL    |       |
| email | varchar(50) | YES  | UNI | NULL    |       |
+-------+-------------+------+-----+---------+-------+
+------+
| name |
+------+
| Asha |
+------+
+------------+
| email      |
+------------+
| a@mail.com |
+------------+
+----+------+
| id | name |
+----+------+
|  1 | Asha |
+----+------+
+------+-----------+
| id   | course_id |
+------+-----------+
|    1 |         1 |
+------+-----------+
+------+
| age  |
+------+
|   20 |
+------+
+------+-------+
| id   | city  |
+------+-------+
|    1 | Delhi |
+------+-------+
+----+------+
| id | name |
+----+------+
|  1 | Asha |
|  2 | Ravi |
+----+------+
*/