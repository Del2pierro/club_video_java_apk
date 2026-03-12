package clubvideo.dao;

import clubvideo.model.Cassette;
import clubvideo.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des Cassettes dans la base de données.
 */
public class CassetteDAO {

    public List<Cassette> getAllCassettes() {
        List<Cassette> cassettes = new ArrayList<>();
        String query = "SELECT * FROM cassette";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                cassettes.add(new Cassette(
                        rs.getInt("id_cassette"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getInt("duree"),
                        rs.getDouble("prix"),
                        rs.getString("categorie")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cassettes;
    }

    public void addCassette(Cassette cassette) {
        String query = "INSERT INTO cassette (titre, auteur, duree, prix, categorie) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, cassette.getTitre());
            pstmt.setString(2, cassette.getAuteur());
            pstmt.setInt(3, cassette.getDuree());
            pstmt.setDouble(4, cassette.getPrix());
            pstmt.setString(5, cassette.getCategorie());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCassette(Cassette cassette) {
        String query = "UPDATE cassette SET titre = ?, auteur = ?, duree = ?, prix = ?, categorie = ? WHERE id_cassette = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, cassette.getTitre());
            pstmt.setString(2, cassette.getAuteur());
            pstmt.setInt(3, cassette.getDuree());
            pstmt.setDouble(4, cassette.getPrix());
            pstmt.setString(5, cassette.getCategorie());
            pstmt.setInt(6, cassette.getIdCassette());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCassette(int id) {
        String query = "DELETE FROM cassette WHERE id_cassette = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int countTotalCassettes() {
        String query = "SELECT COUNT(*) FROM cassette";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
