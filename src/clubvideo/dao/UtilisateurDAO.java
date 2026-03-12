package clubvideo.dao;

import clubvideo.util.DatabaseConnection;
import java.sql.*;

public class UtilisateurDAO {

    public boolean validateLogin(String username, String password) {
        String query = "SELECT * FROM utilisateur WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next(); // True si une ligne correspond
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
