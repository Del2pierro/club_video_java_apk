package clubvideo.controller;

import clubvideo.MainApp;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

public class MainController {

    @FXML private StackPane contentArea;

    @FXML
    public void initialize() {
        showDashboard(); // Charge le dashboard par défaut au lancement
    }

    @FXML
    private void showDashboard() {
        loadView("/clubvideo/view/Dashboard.fxml");
    }

    @FXML
    private void showAbonnes() {
        loadView("/clubvideo/view/AbonneView.fxml");
    }

    @FXML
    private void showCassettes() {
        loadView("/clubvideo/view/CassetteView.fxml");
    }

    @FXML
    private void showLocations() {
        loadView("/clubvideo/view/LocationView.fxml");
    }

    @FXML
    private void showContact() {
        // En supposant qu'une vue Contact existe ou sera créée
        loadView("/clubvideo/view/ContactView.fxml");
    }

    @FXML
    private void handleLogout() throws Exception {
        MainApp.showLoginView();
    }

    private void loadView(String fxmlPath) {
        try {
            Node node = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().setAll(node);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
