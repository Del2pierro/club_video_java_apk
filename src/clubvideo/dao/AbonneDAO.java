package clubvideo.dao;

import clubvideo.model.Abonne;
import clubvideo.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des Abonnés dans la base de données.
 */
public class AbonneDAO {

    public List<Abonne> getAllAbonnes() {
        List<Abonne> abonnes = new ArrayList<>();
        String query = "SELECT * FROM abonne";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                abonnes.add(new Abonne(
                        rs.getInt("id_abonne"),
                        rs.getString("nom"),
                        rs.getString("adresse"),
                        rs.getDate("date_abonnement").toLocalDate(),
                        rs.getDate("date_entree").toLocalDate()
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return abonnes;
    }

    public void addAbonne(Abonne abonne) {
        String query = "INSERT INTO abonne (nom, adresse, date_abonnement, date_entree) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, abonne.getNom());
            pstmt.setString(2, abonne.getAdresse());
            pstmt.setDate(3, Date.valueOf(abonne.getDateAbonnement()));
            pstmt.setDate(4, Date.valueOf(abonne.getDateEntree()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateAbonne(Abonne abonne) {
        String query = "UPDATE abonne SET nom = ?, adresse = ?, date_abonnement = ?, date_entree = ? WHERE id_abonne = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, abonne.getNom());
            pstmt.setString(2, abonne.getAdresse());
            pstmt.setDate(3, Date.valueOf(abonne.getDateAbonnement()));
            pstmt.setDate(4, Date.valueOf(abonne.getDateEntree()));
            pstmt.setInt(5, abonne.getIdAbonne());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAbonne(int id) {
        String query = "DELETE FROM abonne WHERE id_abonne = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int countTotalAbonnes() {
        String query = "SELECT COUNT(*) FROM abonne";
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
