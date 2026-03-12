package clubvideo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe principale de l'application JavaFX.
 */
public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        showLoginView(); // Lancement direct sur l'interface de gestion
    }

    /**
     * Affiche la vue de connexion.
     */
    public static void showLoginView() throws Exception {
        Parent root = FXMLLoader.load(MainApp.class.getResource("/clubvideo/view/Login.fxml"));
        Scene scene = new Scene(root);
        primaryStage.setTitle("Club Vidéo - Connexion");
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void showMainView() throws Exception {
        Parent root = FXMLLoader.load(MainApp.class.getResource("/clubvideo/view/MainLayout.fxml"));
        Scene scene = new Scene(root, 1100, 750);
        primaryStage.setTitle("Gestion Club Vidéo Modernisée");
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
