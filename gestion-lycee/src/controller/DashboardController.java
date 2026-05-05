package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.HBox;
import javafx.scene.image.ImageView;
import javafx.animation.FadeTransition;
import javafx.util.Duration;
//bon
public class DashboardController {

    @FXML
    private HBox content;

    @FXML
    private ImageView imageView;

    @FXML
    public void initialize() {

        // animation
        FadeTransition fade = new FadeTransition(Duration.seconds(1.2), content);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();

        // 🔥 FIX CRASH + IMAGE RESPONSIVE
        imageView.fitWidthProperty().bind(content.widthProperty().divide(2));
        imageView.fitHeightProperty().bind(content.heightProperty());
    }

    private Scene createScene(Parent root) {
        Scene scene = new Scene(root);
        scene.getStylesheets().add(
                getClass().getResource("/view/Style.css").toExternalForm()
        );
        return scene;
    }

    private void openWindow(String path, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(path));
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(createScene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ouvrirGestionEleves() {
        openWindow("/view/eleve.fxml", "Gestion des élèves");
    }

    @FXML
    private void ouvrirGestionProfesseurs() {
        openWindow("/view/professeur.fxml", "Gestion des professeurs");
    }

    @FXML
    private void ouvrirGestionUtilisateurs() {
        openWindow("/view/utilisateur.fxml", "Gestion des utilisateurs");
    }

    @FXML
    private void ouvrirGestionMatieres() {
        openWindow("/view/matiere.fxml", "Gestion des matières");
    }

    @FXML
    private void ouvrirGestionNotes() {
        openWindow("/view/notes.fxml", "Gestion des notes");
    }

    @FXML
    private void ouvrirGestionClasses() {
        showInfo("Module en cours de développement.");
    }

    @FXML
    private void ouvrirGestionAbsences() {
        showInfo("Module en cours de développement.");
    }

    @FXML
    private void ouvrirGestionPaiements() {
        showInfo("Module en cours de développement.");
    }

    @FXML
    private void quitterApplication() {
        System.exit(0);
    }

    private void showInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.show();
    }
}