# DBMS Concepts

## Tools used

- macOS
- VS Code
- Java 25
- MySQL 8.0.44 (ARM)
- MySQL Connector/J 9.4.0

## Topics covered

- Basic queries, joins and union
- Constraints, index, views, alter and drop
- Null functions, grouping and having
- Stored procedure and normalization
- Statement, Prepared and Callable Statement

## How to run

- Run setup first: `mysql -u root -p -t < 00_setup.sql`
- Run files `01` to `10` in order, the same way
- Add your MySQL password in `Demo.java`
- Run Java demo (after `09`): `java -cp "*" Demo.java`