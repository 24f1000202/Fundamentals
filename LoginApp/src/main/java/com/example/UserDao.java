package com.example;

import java.sql.*;

public class UserDao {
    private static final String URL = "jdbc:mysql://localhost:3306/loginapp";

    private Connection connect() throws SQLException {
        try {
            // make sure the mysql jdbc driver is available
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver missing", e);
        }
        return DriverManager.getConnection(URL, "root", System.getenv("DB_PASSWORD"));
    }

    // returns false if the username is already taken
    public boolean addUser(String username, String password) throws SQLException {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        }
    }

    // returns null if the user does not exist
    public String findPassword(String username) throws SQLException {
        String sql = "SELECT password FROM users WHERE username = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("password") : null;
            }
        }
    }
}
