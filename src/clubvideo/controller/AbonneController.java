package clubvideo.controller;

import clubvideo.dao.AbonneDAO;
import clubvideo.model.Abonne;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class AbonneController {

    @FXML private TextField nomField;
    @FXML private TextField adresseField;
    @FXML private DatePicker dateAbonnementPicker;
    @FXML private DatePicker dateEntreePicker;

    @FXML private TableView<Abonne> abonneTable;
    @FXML private TableColumn<Abonne, Integer> idCol;
    @FXML private TableColumn<Abonne, String> nomCol;
    @FXML private TableColumn<Abonne, String> adresseCol;
    @FXML private TableColumn<Abonne, LocalDate> dateAboCol;
    @FXML private TableColumn<Abonne, LocalDate> dateEntreeCol;

    private AbonneDAO abonneDAO = new AbonneDAO();
    private ObservableList<Abonne> abonneList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("idAbonne"));
        nomCol.setCellValueFactory(new PropertyValueFactory<>("nom"));
        adresseCol.setCellValueFactory(new PropertyValueFactory<>("adresse"));
        dateAboCol.setCellValueFactory(new PropertyValueFactory<>("dateAbonnement"));
        dateEntreeCol.setCellValueFactory(new PropertyValueFactory<>("dateEntree"));

        refreshTable();

        // Listener pour remplir le formulaire lors de la sélection
        abonneTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                nomField.setText(newVal.getNom());
                adresseField.setText(newVal.getAdresse());
                dateAbonnementPicker.setValue(newVal.getDateAbonnement());
                dateEntreePicker.setValue(newVal.getDateEntree());
            }
        });
    }

    private void refreshTable() {
        abonneList.setAll(abonneDAO.getAllAbonnes());
        abonneTable.setItems(abonneList);
    }

    @FXML
    private void handleAdd() {
        Abonne abonne = new Abonne(0, nomField.getText(), adresseField.getText(), 
                dateAbonnementPicker.getValue(), dateEntreePicker.getValue());
        abonneDAO.addAbonne(abonne);
        refreshTable();
        handleClear();
    }

    @FXML
    private void handleUpdate() {
        Abonne selected = abonneTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setNom(nomField.getText());
            selected.setAdresse(adresseField.getText());
            selected.setDateAbonnement(dateAbonnementPicker.getValue());
            selected.setDateEntree(dateEntreePicker.getValue());
            abonneDAO.updateAbonne(selected);
            refreshTable();
        }
    }

    @FXML
    private void handleDelete() {
        Abonne selected = abonneTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            abonneDAO.deleteAbonne(selected.getIdAbonne());
            refreshTable();
        }
    }

    @FXML
    private void handleClear() {
        nomField.clear();
        adresseField.clear();
        dateAbonnementPicker.setValue(null);
        dateEntreePicker.setValue(null);
    }
}
