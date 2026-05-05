package controller;

import dao.UtilisateurDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.animation.FadeTransition;
import javafx.util.Duration;
import model.Utilisateur;
import util.Session;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    private Button loginButton;

    @FXML
    private void handleLogin(ActionEvent event) {

        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Veuillez remplir tous les champs !");
            return;
        }

        UtilisateurDAO dao = new UtilisateurDAO();
        Utilisateur utilisateur = dao.login(username, password);

        if (utilisateur != null) {

            Session.setUtilisateur(utilisateur);

            try {
                Parent root;

                if (utilisateur.getRole().equalsIgnoreCase("admin")) {
                    root = FXMLLoader.load(getClass().getResource("/view/dashboard.fxml"));
                } else if (utilisateur.getRole().equalsIgnoreCase("eleve")) {
                    root = FXMLLoader.load(getClass().getResource("/view/dashboard_eleve.fxml"));
                } else {
                    root = FXMLLoader.load(getClass().getResource("/view/dashboard_prof.fxml"));
                }

                Scene scene = new Scene(root);

                // 🔥 CSS GLOBAL
                scene.getStylesheets().add(
                        getClass().getResource("/view/Style.css").toExternalForm()
                );

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(scene);

                // animation
                root.setOpacity(0);
                FadeTransition fade = new FadeTransition(Duration.seconds(0.7), root);
                fade.setFromValue(0);
                fade.setToValue(1);
                fade.play();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            showError("Nom d'utilisateur ou mot de passe incorrect !");
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }
}