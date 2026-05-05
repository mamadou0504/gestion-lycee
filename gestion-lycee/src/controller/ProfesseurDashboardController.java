package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class ProfesseurDashboardController {

    @FXML
    private AnchorPane mainPane;

    // =========================
    // CHANGER PAGE (CORRIGÉ)
    // =========================
    private void changerPage(String fxml) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/" + fxml));
            Parent root = loader.load();

            // Remplace le contenu du dashboard
            mainPane.getChildren().clear();
            mainPane.getChildren().add(root);

            // Ajuster la taille automatiquement
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);

        } catch (Exception e) {
            System.out.println("❌ FXML introuvable : " + fxml);
            e.printStackTrace();
        }
    }

    // =========================
    // ACTIONS BOUTONS
    // =========================

    @FXML
    private void gererNotes() {
        changerPage("notes.fxml");
    }

    @FXML
    private void voirMesEleves() {
        changerPage("eleves.fxml");
    }

    @FXML
    private void voirInfos() {
        changerPage("profil.fxml");
    }

    @FXML
    private void logout() {
        changerPage("login.fxml");
    }
}