package org.example.repository;

import org.example.models.Link;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LinkRepository {

    private static final String URL = "jdbc:mysql://localhost:8889/shortener";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public boolean existsByShortLink(String shortLink) {
        String sql = "SELECT id FROM links WHERE short_link = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, shortLink);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void save(String original, String shortLink) {
        String sql = "INSERT INTO links(original, short_link) VALUES(?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, original);
            ps.setString(2, shortLink);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Link> findAll() {
        String sql = "SELECT * FROM links";
        List<Link> links = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                links.add(new Link(
                        rs.getInt("id"),
                        rs.getString("original"),
                        rs.getString("short_link")
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return links;
    }

    public void delete(int id) {
        String sql = "DELETE FROM links WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
