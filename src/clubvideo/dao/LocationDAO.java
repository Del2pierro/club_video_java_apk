package clubvideo.dao;

import clubvideo.model.Location;
import clubvideo.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des Locations.
 */
public class LocationDAO {

    /**
     * Récupère toutes les locations en cours ou passées avec les noms des abonnés et titres des films.
     */
    public List<Location> getAllLocations() {
        List<Location> locations = new ArrayList<>();
        String query = "SELECT l.*, a.nom as nom_abonne, c.titre as titre_cassette " +
                       "FROM location l " +
                       "JOIN abonne a ON l.id_abonne = a.id_abonne " +
                       "JOIN cassette c ON l.id_cassette = c.id_cassette";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Location loc = new Location(
                        rs.getInt("id_location"),
                        rs.getInt("id_abonne"),
                        rs.getInt("id_cassette"),
                        rs.getDate("date_location").toLocalDate(),
                        rs.getDate("date_retour") != null ? rs.getDate("date_retour").toLocalDate() : null
                );
                loc.setNomAbonne(rs.getString("nom_abonne"));
                loc.setTitreCassette(rs.getString("titre_cassette"));
                locations.add(loc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return locations;
    }

    /**
     * Compte le nombre de cassettes actuellement louées par un abonné (date_retour est null).
     */
    public int countActiveRentals(int idAbonne) {
        String query = "SELECT COUNT(*) FROM location WHERE id_abonne = ? AND date_retour IS NULL";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idAbonne);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Enregistre une nouvelle location.
     */
    public boolean addLocation(int idAbonne, int idCassette) {
        // Règle métier : max 3 cassettes
        if (countActiveRentals(idAbonne) >= 3) {
            return false; // Indique que la location est refusée
        }

        String query = "INSERT INTO location (id_abonne, id_cassette, date_location) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idAbonne);
            pstmt.setInt(2, idCassette);
            pstmt.setDate(3, Date.valueOf(LocalDate.now()));
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Enregistre le retour d'une cassette.
     */
    public void registerReturn(int idLocation) {
        String query = "UPDATE location SET date_retour = ? WHERE id_location = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setDate(1, Date.valueOf(LocalDate.now()));
            pstmt.setInt(2, idLocation);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int countTotalActiveLocations() {
        String query = "SELECT COUNT(*) FROM location WHERE date_retour IS NULL";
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

    public List<String> getRecentActivities(int limit) {
        List<String> activities = new ArrayList<>();
        String query = "SELECT a.nom, c.titre, l.date_location " +
                       "FROM location l " +
                       "JOIN abonne a ON l.id_abonne = a.id_abonne " +
                       "JOIN cassette c ON l.id_cassette = c.id_cassette " +
                       "ORDER BY l.date_location DESC LIMIT ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, limit);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    activities.add("• Location : " + rs.getString("titre") + " par " + rs.getString("nom"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return activities;
    }
}
