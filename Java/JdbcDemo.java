import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcDemo {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/garden";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "--"; // keep real passwords out of source files

    public static void main(String[] args) {
        // try with resources closes the connection when this block ends
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            insertPlant(connection, "Tulsi");
            printPlants(connection);
        } catch (SQLException exception) {
            System.out.println("Database error: " + exception.getMessage());
        }
    }

    // placeholders keep user text separate from sql structure
    private static void insertPlant(Connection connection, String plantName) throws SQLException {
        String query = "INSERT INTO plants (name) VALUES (?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, plantName);
            statement.executeUpdate();
        }
    }

    private static void printPlants(Connection connection) throws SQLException {
        String query = "SELECT id, name FROM plants";
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                System.out.println(result.getInt("id") + " " + result.getString("name"));
            }
        }
    }
}

/* output
1 Tulsi
I connected to MySQL using JDBC, inserted a record with a PreparedStatement
Read it back with a ResultSet
*/