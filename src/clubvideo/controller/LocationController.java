package clubvideo.controller;

import clubvideo.dao.AbonneDAO;
import clubvideo.dao.CassetteDAO;
import clubvideo.dao.LocationDAO;
import clubvideo.model.Abonne;
import clubvideo.model.Cassette;
import clubvideo.model.Location;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class LocationController {

    @FXML private ComboBox<Abonne> abonneCombo;
    @FXML private ComboBox<Cassette> cassetteCombo;

    @FXML private TableView<Location> locationTable;
    @FXML private TableColumn<Location, Integer> idCol;
    @FXML private TableColumn<Location, String> abonneCol;
    @FXML private TableColumn<Location, String> cassetteCol;
    @FXML private TableColumn<Location, LocalDate> dateLocCol;
    @FXML private TableColumn<Location, LocalDate> dateRetCol;

    private LocationDAO locationDAO = new LocationDAO();
    private AbonneDAO abonneDAO = new AbonneDAO();
    private CassetteDAO cassetteDAO = new CassetteDAO();

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("idLocation"));
        abonneCol.setCellValueFactory(new PropertyValueFactory<>("nomAbonne"));
        cassetteCol.setCellValueFactory(new PropertyValueFactory<>("titreCassette"));
        dateLocCol.setCellValueFactory(new PropertyValueFactory<>("dateLocation"));
        dateRetCol.setCellValueFactory(new PropertyValueFactory<>("dateRetour"));

        loadCombos();
        refreshTable();
    }

    private void loadCombos() {
        abonneCombo.setItems(FXCollections.observableArrayList(abonneDAO.getAllAbonnes()));
        cassetteCombo.setItems(FXCollections.observableArrayList(cassetteDAO.getAllCassettes()));
    }

    private void refreshTable() {
        locationTable.setItems(FXCollections.observableArrayList(locationDAO.getAllLocations()));
    }

    @FXML
    private void handleRent() {
        Abonne abonne = abonneCombo.getSelectionModel().getSelectedItem();
        Cassette cassette = cassetteCombo.getSelectionModel().getSelectedItem();

        if (abonne == null || cassette == null) {
            showAlert("Attention", "Veuillez sélectionner un abonné et une cassette.");
            return;
        }

        boolean success = locationDAO.addLocation(abonne.getIdAbonne(), cassette.getIdCassette());
        if (success) {
            refreshTable();
            abonneCombo.getSelectionModel().clearSelection();
            cassetteCombo.getSelectionModel().clearSelection();
        } else {
            showAlert("Refus de location", "Cet abonné a déjà 3 cassettes en cours de location.");
        }
    }

    @FXML
    private void handleReturn() {
        Location selected = locationTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (selected.getDateRetour() != null) {
                showAlert("Info", "Cette cassette a déjà été retournée.");
                return;
            }
            locationDAO.registerReturn(selected.getIdLocation());
            refreshTable();
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
