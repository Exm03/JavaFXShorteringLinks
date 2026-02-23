package org.example;

import java.sql.*;

public class DB {

    private static final String URL = "jdbc:mysql://localhost:8889/shortener";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static boolean linkExists(String shortLink) {

        try (Connection conn = getConnection()) {
            String sql = "SELECT id FROM links WHERE short_link = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, shortLink);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void addLink(String original, String shortLink) {

        try (Connection conn = getConnection()) {

            String sql = "INSERT INTO links(original, short_link) VALUES(?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, original);
            ps.setString(2, shortLink);

            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static  ResultSet getLinks() throws SQLException {
        Connection conn = getConnection();
        Statement st = conn.createStatement();
        String sql  = "SELECT * FROM links";
        return st.executeQuery(sql);
    }
}
