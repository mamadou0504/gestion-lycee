package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import model.Utilisateur;
import util.Session;

public class EleveDashboardController {

    @FXML
    private Label nomLabel;

    @FXML
    public void initialize() {

        Utilisateur u = Session.getUtilisateur();

        if (u != null) {
            nomLabel.setText("Bienvenue " + u.getUsername());
        } else {
            nomLabel.setText("Bienvenue");
        }
    }

    @FXML
    private void voirNotes() {
        System.out.println("Afficher notes élève");
    }

    @FXML
    private void voirAbsences() {
        System.out.println("Afficher absences élève");
    }

    @FXML
    private void logout(ActionEvent event) {

        Session.clear();

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();

            ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}