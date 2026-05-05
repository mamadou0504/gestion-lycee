package controller;

import dao.UtilisateurDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Utilisateur;

public class UtilisateurController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> roleBox;

    @FXML private TableView<Utilisateur> table;
    @FXML private TableColumn<Utilisateur, Integer> colId;
    @FXML private TableColumn<Utilisateur, String> colUsername;
    @FXML private TableColumn<Utilisateur, String> colRole;

    private UtilisateurDAO dao = new UtilisateurDAO();
    private ObservableList<Utilisateur> list = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        roleBox.getItems().addAll("admin", "eleve", "professeur");

        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        colUsername.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getUsername()));

        colRole.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getRole()));

        loadData();
    }

    private void loadData() {
        list.setAll(dao.getAllUtilisateurs()); // ✅ ton DAO
        table.setItems(list);
    }

    @FXML
    private void ajouterUtilisateur() {

        String username = usernameField.getText();
        String password = passwordField.getText();
        String role = roleBox.getValue();

        if (username.isEmpty() || password.isEmpty() || role == null) {
            showAlert("Remplir tous les champs !");
            return;
        }

        Utilisateur u = new Utilisateur();
        u.setUsername(username);
        u.setPassword(password);
        u.setRole(role);

        dao.ajouterUtilisateur(u); // ✅ ton DAO

        loadData();

        usernameField.clear();
        passwordField.clear();
        roleBox.setValue(null);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setContentText(msg);
        alert.show();
    }
}