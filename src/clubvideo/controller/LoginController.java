package clubvideo.controller;

import clubvideo.MainApp;
import clubvideo.dao.UtilisateurDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private UtilisateurDAO userDAO = new UtilisateurDAO();

    @FXML
    private void handleLogin() {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        if (userDAO.validateLogin(user, pass)) {
            try {
                MainApp.showMainView();
            } catch (Exception e) {
                e.printStackTrace();
                errorLabel.setText("Erreur lors du chargement de l'accueil.");
            }
        } else {
            errorLabel.setText("Identifiants incorrects.");
        }
    }
}
