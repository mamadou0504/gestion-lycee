package dao;

import model.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/*
 * DAO pour la table utilisateur
 */
public class UtilisateurDAO {

    /*
     * LOGIN (AUTHENTIFICATION)
     */
    public Utilisateur login(String username, String password) {

        String sql = "SELECT * FROM utilisateur WHERE username=? AND password=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getObject("eleve_id") != null ? rs.getInt("eleve_id") : null,
                        rs.getObject("professeur_id") != null ? rs.getInt("professeur_id") : null
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    /*
     * AJOUT UTILISATEUR
     */
    public boolean ajouterUtilisateur(Utilisateur utilisateur) {

        String sql = "INSERT INTO utilisateur(username, password, role, eleve_id, professeur_id) VALUES(?,?,?,?,?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, utilisateur.getUsername());
            ps.setString(2, utilisateur.getPassword());
            ps.setString(3, utilisateur.getRole());

            // eleve
            if (utilisateur.getEleveId() != null) {
                ps.setInt(4, utilisateur.getEleveId());
            } else {
                ps.setNull(4, java.sql.Types.INTEGER);
            }

            // professeur
            if (utilisateur.getProfesseurId() != null) {
                ps.setInt(5, utilisateur.getProfesseurId());
            } else {
                ps.setNull(5, java.sql.Types.INTEGER);
            }

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    /*
     * RECUPERER TOUS LES UTILISATEURS
     */
    public List<Utilisateur> getAllUtilisateurs() {

        List<Utilisateur> liste = new ArrayList<>();

        String sql = "SELECT * FROM utilisateur";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Utilisateur u = new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getObject("eleve_id") != null ? rs.getInt("eleve_id") : null,
                        rs.getObject("professeur_id") != null ? rs.getInt("professeur_id") : null
                );

                liste.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
}