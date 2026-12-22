USE college_demo;

-- a stored procedure is sql saved in the database
DROP PROCEDURE IF EXISTS get_by_city;
DELIMITER //
CREATE PROCEDURE get_by_city(IN p_city VARCHAR(40))
BEGIN
    SELECT name, marks FROM students WHERE city = p_city;
END //
DELIMITER ;

CALL get_by_city('Pune');

/* output
+-------+-------+
| name  | marks |
+-------+-------+
| Asha  |    85 |
| Karan |  NULL |
+-------+-------+
yash@Yashs-MacBook-Air-2 DBMS % 
*/