package controller;

import dao.MatiereDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Matiere;

import java.util.List;

/*
 * Controller responsable de la gestion des matières
 */

public class MatieresController {

    // Table
    @FXML
    private TableView<Matiere> tableMatieres;

    @FXML
    private TableColumn<Matiere, Integer> colId;

    @FXML
    private TableColumn<Matiere, String> colNom;

    @FXML
    private TableColumn<Matiere, Integer> colCoefficient;

    // Champs formulaire
    @FXML
    private TextField nomField;

    @FXML
    private TextField coefficientField;

    // Champ recherche
    @FXML
    private TextField rechercheField;

    // Liste observable
    private ObservableList<Matiere> listeMatieres = FXCollections.observableArrayList();

    /*
     * Initialisation automatique
     */

    @FXML
    public void initialize() {

        colId.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());

        colNom.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNom()));

        colCoefficient.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getCoefficient()).asObject());

        chargerMatieres();
    }

    /*
     * Charger les matières
     */

    private void chargerMatieres() {

        MatiereDAO dao = new MatiereDAO();

        List<Matiere> matieres = dao.getAllMatieres();

        listeMatieres.clear();
        listeMatieres.addAll(matieres);

        tableMatieres.setItems(listeMatieres);
    }

    /*
     * Ajouter matière
     */

    @FXML
    private void ajouterMatiere() {

        String nom = nomField.getText();
        String coefText = coefficientField.getText();

        if (nom.isEmpty() || coefText.isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Veuillez remplir tous les champs !");
            alert.show();
            return;
        }

        int coefficient = Integer.parseInt(coefText);

        Matiere matiere = new Matiere(0, nom, coefficient);

        MatiereDAO dao = new MatiereDAO();

        boolean success = dao.ajouterMatiere(matiere);

        if (success) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Matière ajoutée avec succès !");
            alert.show();

            viderChamps();
            chargerMatieres();

        } else {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Erreur lors de l'ajout !");
            alert.show();
        }
    }

    /*
     * Modifier matière
     */

    @FXML
    private void modifierMatiere() {

        Matiere matiere = tableMatieres.getSelectionModel().getSelectedItem();

        if (matiere == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Sélectionnez une matière !");
            alert.show();
            return;
        }

        matiere.setNom(nomField.getText());
        matiere.setCoefficient(Integer.parseInt(coefficientField.getText()));

        MatiereDAO dao = new MatiereDAO();

        dao.modifierMatiere(matiere);

        chargerMatieres();
        viderChamps();
    }

    /*
     * Supprimer matière
     */

    @FXML
    private void supprimerMatiere() {

        Matiere matiere = tableMatieres.getSelectionModel().getSelectedItem();

        if (matiere == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Sélectionnez une matière !");
            alert.show();
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setContentText("Supprimer cette matière ?");

        if (confirmation.showAndWait().get() == ButtonType.OK) {

            MatiereDAO dao = new MatiereDAO();

            boolean success = dao.supprimerMatiere(matiere.getId());

            if (success) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Matière supprimée !");
                alert.show();

                chargerMatieres();

            } else {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Impossible de supprimer cette matière car elle est utilisée par un professeur.");
                alert.show();
            }
        }
    }

    /*
     * Sélection dans la table
     */

    @FXML
    private void selectionMatiere() {

        Matiere matiere = tableMatieres.getSelectionModel().getSelectedItem();

        if (matiere != null) {

            nomField.setText(matiere.getNom());
            coefficientField.setText(String.valueOf(matiere.getCoefficient()));
        }
    }

    /*
     * Recherche en temps réel
     */

    @FXML
    private void rechercherMatiere() {

        String motCle = rechercheField.getText().toLowerCase();

        ObservableList<Matiere> resultat = FXCollections.observableArrayList();

        for (Matiere m : listeMatieres) {

            if (m.getNom().toLowerCase().contains(motCle)) {

                resultat.add(m);
            }
        }

        tableMatieres.setItems(resultat);
    }

    /*
     * Vider les champs
     */

    private void viderChamps() {

        nomField.clear();
        coefficientField.clear();
    }

}