package controller;

import dao.DBConnection;
import dao.ProfesseurDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Matiere;
import model.Professeur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

/*
 * Controller responsable de la gestion des professeurs
 */

public class ProfesseurController {

    // TableView
    @FXML
    private TableView<Professeur> tableProfesseurs;

    // Colonnes
    @FXML
    private TableColumn<Professeur, Integer> colId;

    @FXML
    private TableColumn<Professeur, String> colNom;

    @FXML
    private TableColumn<Professeur, String> colPrenom;

    @FXML
    private TableColumn<Professeur, String> colSpecialite;

    @FXML
    private TableColumn<Professeur, String> colTelephone;

    @FXML
    private TableColumn<Professeur, String> colEmail;

    @FXML
    private TableColumn<Professeur, String> colMatiere;

    // Champs formulaire
    @FXML
    private TextField nomField;

    @FXML
    private TextField prenomField;

    @FXML
    private TextField specialiteField;

    @FXML
    private TextField telephoneField;

    @FXML
    private TextField emailField;

    // Recherche
    @FXML
    private TextField rechercheField;

    // ComboBox matière
    @FXML
    private ComboBox<Matiere> matiereComboBox;

    // Liste observable
    private ObservableList<Professeur> listeProfesseurs = FXCollections.observableArrayList();

    /*
     * Initialisation automatique
     */

    @FXML
    public void initialize() {

        colId.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());

        colNom.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNom()));

        colPrenom.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPrenom()));

        colSpecialite.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getSpecialite()));

        colTelephone.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTelephone()));

        colEmail.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));

        // Afficher nom matière au lieu de matiere_id
        colMatiere.setCellValueFactory(cellData -> {

            int matiereId = cellData.getValue().getMatiere_id();

            try {

                Connection connection = DBConnection.getConnection();

                String sql = "SELECT nom FROM matiere WHERE id=?";

                PreparedStatement ps = connection.prepareStatement(sql);

                ps.setInt(1, matiereId);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    return new javafx.beans.property.SimpleStringProperty(rs.getString("nom"));
                }

            } catch (Exception e) {

                e.printStackTrace();
            }

            return new javafx.beans.property.SimpleStringProperty("Inconnue");
        });

        chargerProfesseurs();
        chargerMatieres();

        /*
         * 🔥 SELECTION PROPRE (REMPLACE onMouseClicked)
         */
        tableProfesseurs.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, professeur) -> {

                    if (professeur != null) {

                        nomField.setText(professeur.getNom());
                        prenomField.setText(professeur.getPrenom());
                        specialiteField.setText(professeur.getSpecialite());
                        telephoneField.setText(professeur.getTelephone());
                        emailField.setText(professeur.getEmail());

                        // Sélection automatique matière
                        for (Matiere m : matiereComboBox.getItems()) {

                            if (m.getId() == professeur.getMatiere_id()) {

                                matiereComboBox.setValue(m);
                                break;
                            }
                        }
                    }
                }
        );
    }

    /*
     * Charger les professeurs
     */

    private void chargerProfesseurs() {

        ProfesseurDAO dao = new ProfesseurDAO();

        List<Professeur> profs = dao.getAllProfesseurs();

        listeProfesseurs.clear();
        listeProfesseurs.addAll(profs);

        tableProfesseurs.setItems(listeProfesseurs);
    }

    /*
     * Charger matières dans ComboBox
     */

    private void chargerMatieres() {

        try {

            matiereComboBox.getItems().clear();

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM matiere";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Matiere matiere = new Matiere(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getInt("coefficient")
                );

                matiereComboBox.getItems().add(matiere);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    /*
     * Recherche en temps réel
     */

    @FXML
    private void rechercherProfesseur() {

        String motCle = rechercheField.getText().toLowerCase();

        ObservableList<Professeur> resultat = FXCollections.observableArrayList();

        for (Professeur p : listeProfesseurs) {

            if (p.getNom().toLowerCase().contains(motCle)
                    || p.getPrenom().toLowerCase().contains(motCle)) {

                resultat.add(p);
            }
        }

        tableProfesseurs.setItems(resultat);
    }

    /*
     * Ajouter professeur
     */

    @FXML
    private void ajouterProfesseur() {

        String nom = nomField.getText();
        String prenom = prenomField.getText();
        String specialite = specialiteField.getText();
        String telephone = telephoneField.getText();
        String email = emailField.getText();

        Matiere matiere = matiereComboBox.getValue();

        if (nom.isEmpty() || prenom.isEmpty() || matiere == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Veuillez remplir les champs obligatoires !");
            alert.show();
            return;
        }

        Professeur professeur = new Professeur(
                0,
                nom,
                prenom,
                specialite,
                telephone,
                email,
                matiere.getId()
        );

        ProfesseurDAO dao = new ProfesseurDAO();

        boolean success = dao.ajouterProfesseur(professeur);

        if (success) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Professeur ajouté avec succès !");
            alert.show();

            chargerProfesseurs();
            viderChamps(); // ✅

        } else {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Erreur lors de l'ajout !");
            alert.show();
        }
    }

    /*
     * Supprimer professeur
     */

    @FXML
    private void supprimerProfesseur() {

        Professeur p = tableProfesseurs.getSelectionModel().getSelectedItem();

        if (p == null) {
            new Alert(Alert.AlertType.WARNING, "Sélectionnez un professeur").show();
            return;
        }

        boolean ok = new ProfesseurDAO().supprimerProfesseur(p.getId());

        if (ok) {

            new Alert(Alert.AlertType.INFORMATION, "Professeur supprimé").show();

            chargerProfesseurs();

        } else {

            new Alert(Alert.AlertType.ERROR,
                    "Impossible de supprimer : ce professeur est lié à des élèves."
            ).show();
        }
    }

    /*
     * Modifier professeur
     */

    @FXML
    private void modifierProfesseur() {

        Professeur professeur = tableProfesseurs.getSelectionModel().getSelectedItem();

        if (professeur == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Sélectionnez un professeur !");
            alert.show();
            return;
        }

        professeur.setNom(nomField.getText());
        professeur.setPrenom(prenomField.getText());
        professeur.setSpecialite(specialiteField.getText());
        professeur.setTelephone(telephoneField.getText());
        professeur.setEmail(emailField.getText());

        Matiere matiere = matiereComboBox.getValue();

        if (matiere != null) {
            professeur.setMatiere_id(matiere.getId());
        }

        ProfesseurDAO dao = new ProfesseurDAO();

        dao.modifierProfesseur(professeur);

        chargerProfesseurs();
        viderChamps(); // ✅
    }

    /*
     * Vider les champs formulaire
     */

    private void viderChamps() {

        nomField.clear();
        prenomField.clear();
        specialiteField.clear();
        telephoneField.clear();
        emailField.clear();

        matiereComboBox.setValue(null);

        tableProfesseurs.getSelectionModel().clearSelection();
    }
}