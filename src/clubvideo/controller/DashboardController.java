package clubvideo.controller;

import clubvideo.dao.AbonneDAO;
import clubvideo.dao.CassetteDAO;
import clubvideo.dao.LocationDAO;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Contrôleur pour la vue Dashboard.
 * Gère l'affichage des statistiques réelles avec mise à jour automatique.
 */
public class DashboardController {

    @FXML private Label totalAbonnesLabel;
    @FXML private Label totalCassettesLabel;
    @FXML private Label activeLocationsLabel;
    @FXML private Label lastUpdateLabel;
    @FXML private VBox activitiesContainer;

    private final AbonneDAO abonneDAO = new AbonneDAO();
    private final CassetteDAO cassetteDAO = new CassetteDAO();
    private final LocationDAO locationDAO = new LocationDAO();

    @FXML
    public void initialize() {
        refreshStatistics();
        setupAutoRefresh();
    }

    /**
     * Rafraîchissement automatique toutes les 10 secondes.
     */
    private void setupAutoRefresh() {
        Timeline timeline = new Timeline(
            new KeyFrame(Duration.seconds(10), event -> refreshStatistics())
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    /**
     * Récupère les données réelles et met à jour l'interface.
     */
    @FXML
    public void refreshStatistics() {
        try {
            // Mise à jour des chiffres
            totalAbonnesLabel.setText(String.valueOf(abonneDAO.countTotalAbonnes()));
            totalCassettesLabel.setText(String.valueOf(cassetteDAO.countTotalCassettes()));
            activeLocationsLabel.setText(String.valueOf(locationDAO.countTotalActiveLocations()));

            // Mise à jour de l'heure
            if (lastUpdateLabel != null) {
                lastUpdateLabel.setText("Mis à jour à : " + 
                    LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            }

            // Mise à jour des activités récentes
            activitiesContainer.getChildren().clear();
            java.util.List<String> activities = locationDAO.getRecentActivities(5);
            if (activities.isEmpty()) {
                activitiesContainer.getChildren().add(new Label("Aucune activité récente"));
            } else {
                for (String activity : activities) {
                    Label activityLabel = new Label(activity);
                    activityLabel.setStyle("-fx-text-fill: #4e5d78;");
                    activitiesContainer.getChildren().add(activityLabel);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
