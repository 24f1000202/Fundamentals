import java.sql.*;

public class Demo {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college_demo";

        // Change user/password if yours are different
        try (Connection con = DriverManager.getConnection(url, "root", "--")) {
            String input = "' OR '1'='1";   // malicious input

// 1. Statement: input is glued into the SQL (UNSAFE)
            System.out.println("Statement (unsafe):");
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(
                     "SELECT name FROM students WHERE name = '" + input + "'")) {
                print(rs);   // prints every student
            }

// 2. PreparedStatement: input is treated only as a value (SAFE).
            //    Precompiled SQL with ? placeholders.
            System.out.println("PreparedStatement (safe):");
            try (PreparedStatement ps = con.prepareStatement(
                     "SELECT name FROM students WHERE name = ?")) {
                ps.setString(1, input);
                try (ResultSet rs = ps.executeQuery()) {
                    print(rs);   // prints nothing
                }
            }

// 3. CallableStatement: used to call a stored procedure
            System.out.println("CallableStatement:");
            try (CallableStatement cs = con.prepareCall("{call get_by_city(?)}")) {
                cs.setString(1, "Pune");
                try (ResultSet rs = cs.executeQuery()) {
                    print(rs);
                }
            }
        }
    }

    static void print(ResultSet rs) throws SQLException {
        while (rs.next()) {
            System.out.println("  " + rs.getString("name"));
        }
    }
}


/* output
Statement (unsafe):
  Asha
  Ravi
  Meena
  Karan
PreparedStatement (safe):
CallableStatement:
  Asha
  Karan
*/