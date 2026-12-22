USE college_demo;

-- an index makes searching faster
DROP TABLE IF EXISTS t_ix;
CREATE TABLE t_ix (name VARCHAR(30));
CREATE INDEX idx_name ON t_ix(name);
SHOW INDEX FROM t_ix;

-- drop deletes a table and its data
DROP TABLE IF EXISTS t_drop;
CREATE TABLE t_drop (id INT);
SHOW TABLES;
DROP TABLE t_drop;
SHOW TABLES;

-- alter changes a table structure
DROP TABLE IF EXISTS t_al;
CREATE TABLE t_al (id INT);
ALTER TABLE t_al ADD phone VARCHAR(15);
DESCRIBE t_al;
ALTER TABLE t_al DROP COLUMN phone;
DESCRIBE t_al;

-- a view is a saved query that works like a table
CREATE OR REPLACE VIEW pune_students AS SELECT name, marks FROM students WHERE city='Pune';
SELECT * FROM pune_students;


/* output
+-------+------------+----------+--------------+-------------+-----------+-------------+----------+--------+------+------------+---------+---------------+---------+------------+
| Table | Non_unique | Key_name | Seq_in_index | Column_name | Collation | Cardinality | Sub_part | Packed | Null | Index_type | Comment | Index_comment | Visible | Expression |
+-------+------------+----------+--------------+-------------+-----------+-------------+----------+--------+------+------------+---------+---------------+---------+------------+
| t_ix  |          1 | idx_name |            1 | name        | A         |           0 |     NULL |   NULL | YES  | BTREE      |         |               | YES     | NULL       |
+-------+------------+----------+--------------+-------------+-----------+-------------+----------+--------+------+------------+---------+---------------+---------+------------+
+------------------------+
| Tables_in_college_demo |
+------------------------+
| archive                |
| courses                |
| students               |
| t_ai                   |
| t_book                 |
| t_ck                   |
| t_df                   |
| t_drop                 |
| t_fk                   |
| t_ix                   |
| t_nn                   |
| t_pk                   |
| t_un                   |
| t_user                 |
| toppers                |
+------------------------+
+------------------------+
| Tables_in_college_demo |
+------------------------+
| archive                |
| courses                |
| students               |
| t_ai                   |
| t_book                 |
| t_ck                   |
| t_df                   |
| t_fk                   |
| t_ix                   |
| t_nn                   |
| t_pk                   |
| t_un                   |
| t_user                 |
| toppers                |
+------------------------+
+-------+-------------+------+-----+---------+-------+
| Field | Type        | Null | Key | Default | Extra |
+-------+-------------+------+-----+---------+-------+
| id    | int         | YES  |     | NULL    |       |
| phone | varchar(15) | YES  |     | NULL    |       |
+-------+-------------+------+-----+---------+-------+
+-------+------+------+-----+---------+-------+
| Field | Type | Null | Key | Default | Extra |
+-------+------+------+-----+---------+-------+
| id    | int  | YES  |     | NULL    |       |
+-------+------+------+-----+---------+-------+
+-------+-------+
| name  | marks |
+-------+-------+
| Asha  |    85 |
| Karan |  NULL |
*/