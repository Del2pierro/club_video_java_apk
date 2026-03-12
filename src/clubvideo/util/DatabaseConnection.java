package clubvideo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitaire pour gérer la connexion à la base de données MySQL.
 */
public class DatabaseConnection {

    // Paramètres de connexion (A adapter selon votre configuration MySQL)
    private static final String URL = "jdbc:mysql://localhost:3306/club_video?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "P$err#04"; // Par défaut vide sur XAMPP/WAMP

    private static Connection connection = null;

    /**
     * Retourne une instance de connexion à la base de données.
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Chargement du driver JDBC (Optionnel pour les versions récentes de Java)
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Connexion à la base de données réussie !");
            } catch (ClassNotFoundException e) {
                System.err.println("Driver MySQL non trouvé : " + e.getMessage());
            }
        }
        return connection;
    }
}
