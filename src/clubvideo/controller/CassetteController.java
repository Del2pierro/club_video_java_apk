package clubvideo.controller;

import clubvideo.dao.CassetteDAO;
import clubvideo.model.Cassette;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class CassetteController {

    @FXML private TextField titreField;
    @FXML private TextField auteurField;
    @FXML private TextField dureeField;
    @FXML private TextField prixField;
    @FXML private TextField categorieField;

    @FXML private TableView<Cassette> cassetteTable;
    @FXML private TableColumn<Cassette, Integer> idCol;
    @FXML private TableColumn<Cassette, String> titreCol;
    @FXML private TableColumn<Cassette, String> auteurCol;
    @FXML private TableColumn<Cassette, Integer> dureeCol;
    @FXML private TableColumn<Cassette, Double> prixCol;
    @FXML private TableColumn<Cassette, String> catCol;

    private CassetteDAO cassetteDAO = new CassetteDAO();
    private ObservableList<Cassette> cassetteList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("idCassette"));
        titreCol.setCellValueFactory(new PropertyValueFactory<>("titre"));
        auteurCol.setCellValueFactory(new PropertyValueFactory<>("auteur"));
        dureeCol.setCellValueFactory(new PropertyValueFactory<>("duree"));
        prixCol.setCellValueFactory(new PropertyValueFactory<>("prix"));
        catCol.setCellValueFactory(new PropertyValueFactory<>("categorie"));

        refreshTable();

        cassetteTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                titreField.setText(newVal.getTitre());
                auteurField.setText(newVal.getAuteur());
                dureeField.setText(String.valueOf(newVal.getDuree()));
                prixField.setText(String.valueOf(newVal.getPrix()));
                categorieField.setText(newVal.getCategorie());
            }
        });
    }

    private void refreshTable() {
        cassetteList.setAll(cassetteDAO.getAllCassettes());
        cassetteTable.setItems(cassetteList);
    }

    @FXML
    private void handleAdd() {
        try {
            Cassette cassette = new Cassette(0, titreField.getText(), auteurField.getText(),
                    Integer.parseInt(dureeField.getText()), Double.parseDouble(prixField.getText()),
                    categorieField.getText());
            cassetteDAO.addCassette(cassette);
            refreshTable();
            handleClear();
        } catch (NumberFormatException e) {
            showAlert("Erreur", "Veuillez saisir des nombres valides pour la durée et le prix.");
        }
    }

    @FXML
    private void handleUpdate() {
        Cassette selected = cassetteTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                selected.setTitre(titreField.getText());
                selected.setAuteur(auteurField.getText());
                selected.setDuree(Integer.parseInt(dureeField.getText()));
                selected.setPrix(Double.parseDouble(prixField.getText()));
                selected.setCategorie(categorieField.getText());
                cassetteDAO.updateCassette(selected);
                refreshTable();
            } catch (NumberFormatException e) {
                showAlert("Erreur", "Données invalides.");
            }
        }
    }

    @FXML
    private void handleDelete() {
        Cassette selected = cassetteTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            cassetteDAO.deleteCassette(selected.getIdCassette());
            refreshTable();
        }
    }

    @FXML
    private void handleClear() {
        titreField.clear();
        auteurField.clear();
        dureeField.clear();
        prixField.clear();
        categorieField.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
