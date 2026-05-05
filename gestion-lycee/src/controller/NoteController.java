package controller;

import dao.DBConnection;
import dao.NoteDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.beans.property.*;

import model.*;

import java.sql.*;

public class NoteController {

    @FXML private TableView<Note> tableNotes;
    @FXML private TableColumn<Note, Integer> colId;
    @FXML private TableColumn<Note, String> colEleve;
    @FXML private TableColumn<Note, String> colClasse;
    @FXML private TableColumn<Note, String> colMatiere;
    @FXML private TableColumn<Note, String> colProfesseur;
    @FXML private TableColumn<Note, Double> colNote;
    @FXML private TableColumn<Note, String> colType;
    @FXML private TableColumn<Note, String> colSemestre;
    @FXML private TableColumn<Note, Date> colDate;

    @FXML private ComboBox<Classe> classeComboBox;
    @FXML private ComboBox<Eleve> eleveComboBox;
    @FXML private ComboBox<Matiere> matiereComboBox;
    @FXML private ComboBox<Professeur> professeurComboBox;

    @FXML private ComboBox<String> typeComboBox;
    @FXML private ComboBox<String> semestreComboBox;

    @FXML private TextField noteField;
    @FXML private DatePicker datePicker;
    @FXML private TextField rechercheField;
    @FXML private Label moyenneLabel;

    private ObservableList<Note> listeNotes = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // TABLE
        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()).asObject());
        colEleve.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEleveNom()));
        colClasse.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClasseNom()));
        colMatiere.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMatiereNom()));
        colProfesseur.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProfesseurNom()));
        colNote.setCellValueFactory(c -> new SimpleDoubleProperty(c.getValue().getNote()).asObject());
        colType.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTypeNote()));
        colSemestre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSemestre()));
        colDate.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getDate_note()));

        // TYPE NOTE
        typeComboBox.setItems(FXCollections.observableArrayList(
                "Devoir 1", "Devoir 2", "Devoir 3",
                "Composition 1", "Composition 2"
        ));

        // SEMESTRE
        semestreComboBox.setItems(FXCollections.observableArrayList(
                "Semestre 1", "Semestre 2", "Semestre 3"
        ));

        // EVENTS
        classeComboBox.setOnAction(e -> filtrerElevesParClasse());

        professeurComboBox.setOnAction(e -> {
            Professeur p = professeurComboBox.getValue();
            if (p != null) {
                matiereComboBox.getItems().stream()
                        .filter(m -> m.getId() == p.getMatiere_id())
                        .findFirst()
                        .ifPresent(matiereComboBox::setValue);
            }
        });

        tableNotes.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, note) -> {

            if (note != null) {

                noteField.setText(String.valueOf(note.getNote()));
                datePicker.setValue(note.getDate_note().toLocalDate());
                typeComboBox.setValue(note.getTypeNote());
                semestreComboBox.setValue(note.getSemestre());

                // 🔥 MOYENNE LYCÉE
                double moyenne = new NoteDAO().calculMoyenneLycee(note.getEleve_id());
                moyenneLabel.setText("Moyenne : " + String.format("%.2f", moyenne));
            }
        });

        // LOAD
        chargerClasses();
        chargerMatieres();
        chargerProfesseurs();
        chargerNotes();
    }

    // =========================
    // CHARGEMENT
    // =========================

    private void chargerClasses() {
        classeComboBox.getItems().clear();

        try (Connection c = DBConnection.getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT * FROM classe")) {

            while (rs.next()) {
                classeComboBox.getItems().add(new Classe(
                        rs.getInt("id"),
                        rs.getString("nom")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void chargerMatieres() {
        matiereComboBox.getItems().clear();

        try (Connection c = DBConnection.getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT * FROM matiere")) {

            while (rs.next()) {
                matiereComboBox.getItems().add(new Matiere(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getInt("coefficient")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void chargerProfesseurs() {
        professeurComboBox.getItems().clear();

        try (Connection c = DBConnection.getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT * FROM professeur")) {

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
            e.printStackTrace();
        }
    }

    private void filtrerElevesParClasse() {

        Classe classe = classeComboBox.getValue();
        eleveComboBox.getItems().clear();

        if (classe == null) return;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM eleve WHERE classe_id=?")) {

            ps.setInt(1, classe.getId());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                eleveComboBox.getItems().add(new Eleve(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getInt("classe_id"),
                        rs.getString("telephone")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void chargerNotes() {
        listeNotes.setAll(new NoteDAO().getAllNotes());
        tableNotes.setItems(listeNotes);
    }

    // =========================
    // ACTIONS
    // =========================

    @FXML
    private void ajouterNote() {

        try {
            Note note = new Note(
                    0,
                    eleveComboBox.getValue().getId(),
                    matiereComboBox.getValue().getId(),
                    professeurComboBox.getValue().getId(),
                    Double.parseDouble(noteField.getText()),
                    Date.valueOf(datePicker.getValue()),
                    typeComboBox.getValue(),
                    semestreComboBox.getValue()
            );

            new NoteDAO().ajouterNote(note);
            chargerNotes();

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erreur ajout").show();
        }
    }

    @FXML
    private void modifierNote() {

        Note n = tableNotes.getSelectionModel().getSelectedItem();
        if (n == null) return;

        try {

            n.setEleve_id(eleveComboBox.getValue().getId());
            n.setMatiere_id(matiereComboBox.getValue().getId());
            n.setProfesseur_id(professeurComboBox.getValue().getId());

            n.setNote(Double.parseDouble(noteField.getText()));
            n.setDate_note(Date.valueOf(datePicker.getValue()));
            n.setTypeNote(typeComboBox.getValue());
            n.setSemestre(semestreComboBox.getValue());

            new NoteDAO().modifierNote(n);
            chargerNotes();

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erreur modification").show();
        }
    }

    @FXML
    private void supprimerNote() {

        Note n = tableNotes.getSelectionModel().getSelectedItem();
        if (n == null) return;

        new NoteDAO().supprimerNote(n.getId());
        chargerNotes();
    }

    // =========================
    // RECHERCHE
    // =========================

    @FXML
    private void rechercherNote() {

        String mot = rechercheField.getText().trim();

        if (mot.isEmpty()) {
            chargerNotes();
            return;
        }

        NoteDAO dao = new NoteDAO();
        listeNotes.setAll(dao.rechercherParEleve(mot));

        if (!listeNotes.isEmpty()) {
            double moyenne = dao.calculMoyenneLycee(listeNotes.get(0).getEleve_id());
            moyenneLabel.setText("Moyenne : " + String.format("%.2f", moyenne));
        } else {
            moyenneLabel.setText("Moyenne : 0");
        }
    }
}