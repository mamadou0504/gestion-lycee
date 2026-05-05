package controller;

import dao.DBConnection;
import dao.EleveDAO;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Classe;
import model.Eleve;
import model.Professeur;

import java.sql.*;
import java.util.List;

public class EleveController {

    // TABLE
    @FXML private TableView<Eleve> tableEleves;
    @FXML private TableColumn<Eleve, Integer> colId;
    @FXML private TableColumn<Eleve, String> colNom;
    @FXML private TableColumn<Eleve, String> colPrenom;
    @FXML private TableColumn<Eleve, String> colClasse;
    @FXML private TableColumn<Eleve, String> colTelephone;
    @FXML private TableColumn<Eleve, String> colProfesseur;

    // FORM
    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField telephoneField;

    @FXML private ComboBox<Classe> classeComboBox;
    @FXML private ComboBox<Professeur> professeurComboBox;

    @FXML private TextField rechercheField;

    private ObservableList<Eleve> listeEleves = FXCollections.observableArrayList();
    private FilteredList<Eleve> listeFiltre;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getId()).asObject());
        colNom.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNom()));
        colPrenom.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getPrenom()));
        colTelephone.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTelephone()));

        // ✅ NOM CLASSE
        colClasse.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getClasseNom())
        );

        // ✅ NOM PROF
        colProfesseur.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getProfesseurNom())
        );

        chargerEleves();
        chargerClasses();
        chargerProfesseurs();
        activerRecherche();

        // 🔥 SELECTION TABLE
        tableEleves.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, e) -> {

            if (e != null) {

                nomField.setText(e.getNom());
                prenomField.setText(e.getPrenom());
                telephoneField.setText(e.getTelephone());

                // classe
                classeComboBox.getItems().stream()
                        .filter(c -> c.getId() == e.getClasse_id())
                        .findFirst()
                        .ifPresent(classeComboBox::setValue);

                // prof
                professeurComboBox.getItems().stream()
                        .filter(p -> p.getId() == e.getProfesseur_id())
                        .findFirst()
                        .ifPresent(professeurComboBox::setValue);
            }
        });
    }

    // =========================
    // CHARGEMENTS
    // =========================

    private void chargerEleves() {
        List<Eleve> eleves = new EleveDAO().getAllEleves();
        listeEleves.setAll(eleves);
        listeFiltre = new FilteredList<>(listeEleves, e -> true);
        tableEleves.setItems(listeFiltre);
    }

    private void chargerClasses() {

        classeComboBox.getItems().clear();

        try (Connection c = DBConnection.getConnection();
             ResultSet rs = c.prepareStatement("SELECT * FROM classe").executeQuery()) {

            while (rs.next()) {
                classeComboBox.getItems().add(new Classe(
                        rs.getInt("id"),
                        rs.getString("nom")
                ));
            }

        } catch (Exception e) {
            System.out.println("Erreur classes");
        }
    }

    private void chargerProfesseurs() {

        professeurComboBox.getItems().clear();

        try (Connection c = DBConnection.getConnection();
             ResultSet rs = c.prepareStatement("SELECT * FROM professeur").executeQuery()) {

            while (rs.next()) {

                professeurComboBox.getItems().add(new Professeur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("specialite"),
                        rs.getString("telephone"),
                        rs.getString("email"),
                        rs.getInt("matiere_id")
                ));
            }

        } catch (Exception e) {
            System.out.println("Erreur professeurs");
        }
    }

    // =========================
    // CRUD
    // =========================

    @FXML
    private void ajouterEleve() {

        try {
            Eleve e = new Eleve(
                    0,
                    nomField.getText(),
                    prenomField.getText(),
                    classeComboBox.getValue().getId(),
                    telephoneField.getText(),
                    professeurComboBox.getValue().getId()
            );

            new EleveDAO().ajouterEleve(e);
            chargerEleves();
            vider();

        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, "Erreur ajout").show();
        }
    }

    @FXML
    private void modifierEleve() {

        Eleve e = tableEleves.getSelectionModel().getSelectedItem();
        if (e == null) return;

        try {
            e.setNom(nomField.getText());
            e.setPrenom(prenomField.getText());
            e.setTelephone(telephoneField.getText());
            e.setClasse_id(classeComboBox.getValue().getId());
            e.setProfesseur_id(professeurComboBox.getValue().getId());

            new EleveDAO().modifierEleve(e);
            chargerEleves();

        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, "Erreur modification").show();
        }
    }

    @FXML
    private void supprimerEleve() {

        Eleve e = tableEleves.getSelectionModel().getSelectedItem();
        if (e == null) return;

        new EleveDAO().supprimerEleve(e.getId());
        chargerEleves();
        vider();
    }

    // =========================
    // RECHERCHE
    // =========================

    private void activerRecherche() {

        rechercheField.textProperty().addListener((obs, oldVal, val) -> {

            listeFiltre.setPredicate(e -> {

                if (val == null || val.isEmpty()) return true;

                return e.getNom().toLowerCase().contains(val.toLowerCase())
                        || e.getPrenom().toLowerCase().contains(val.toLowerCase());
            });
        });
    }

    // =========================
    // UTIL
    // =========================

    private void vider() {
        nomField.clear();
        prenomField.clear();
        telephoneField.clear();
        classeComboBox.setValue(null);
        professeurComboBox.setValue(null);
    }
}