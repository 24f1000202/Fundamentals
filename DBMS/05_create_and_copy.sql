USE college_demo;

-- mysql copies data into a new table with create table as select
DROP TABLE IF EXISTS toppers;
CREATE TABLE toppers AS SELECT name, marks FROM students WHERE marks > 80;
SELECT * FROM toppers;

-- insert into select copies data into an existing table
DROP TABLE IF EXISTS archive;
CREATE TABLE archive (name VARCHAR(50), marks INT);
INSERT INTO archive SELECT name, marks FROM students;
SELECT * FROM archive;

-- create database makes a new database
CREATE DATABASE IF NOT EXISTS demo_db;
SHOW DATABASES;

-- create table defines columns and data types
DROP TABLE IF EXISTS t_book;
CREATE TABLE t_book (id INT, title VARCHAR(50));
DESCRIBE t_book;

/* output
+-------+-------+
| name  | marks |
+-------+-------+
| Asha  |    85 |
| Meena |    91 |
+-------+-------+
+-------+-------+
| name  | marks |
+-------+-------+
| Asha  |    85 |
| Ravi  |    72 |
| Meena |    91 |
| Karan |  NULL |
+-------+-------+
+--------------------+
| Database           |
+--------------------+
| college_demo       |
| demo_db            |
| garden             |
| information_schema |
| mysql              |
| performance_schema |
| student            |
| sys                |
+--------------------+
+-------+-------------+------+-----+---------+-------+
| Field | Type        | Null | Key | Default | Extra |
+-------+-------------+------+-----+---------+-------+
| id    | int         | YES  |     | NULL    |       |
| title | varchar(50) | YES  |     | NULL    |       |
+-------+-------------+------+-----+---------+-------+

*/