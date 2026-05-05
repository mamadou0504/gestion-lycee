package controller;

import dao.EleveDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.event.ActionEvent;
import model.Eleve;
import model.Utilisateur;
import util.Session;

import java.util.List;

public class ElevesProfController {

    @FXML
    private TableView<Eleve> tableEleves;

    @FXML
    private TableColumn<Eleve, String> colNom;

    @FXML
    private TableColumn<Eleve, String> colPrenom;

    @FXML
    private TableColumn<Eleve, String> colClasse;

    private EleveDAO eleveDAO = new EleveDAO();

    @FXML
    public void initialize() {

        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colClasse.setCellValueFactory(new PropertyValueFactory<>("classeNom"));

        chargerEleves();
    }

    private void chargerEleves() {

        Utilisateur u = Session.getUtilisateur();

        if (u == null) {
            System.out.println("Utilisateur non connecté !");
            return;
        }

        List<Eleve> liste = eleveDAO.getElevesByProfesseur(u.getProfesseurId());

        tableEleves.setItems(FXCollections.observableArrayList(liste));
    }

    @FXML
    private void retourDashboard(ActionEvent event) {

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/dashboard_prof.fxml"));

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            ((Stage)((Node)event.getSource()).getScene().getWindow()).close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}