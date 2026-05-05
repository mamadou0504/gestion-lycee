package dao;

import model.Eleve;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EleveDAO {

    public List<Eleve> getAllEleves() {

        List<Eleve> liste = new ArrayList<>();

        String sql =
                "SELECT e.*, " +
                "c.nom AS classe_nom, " +
                "p.nom AS prof_nom, p.prenom AS prof_prenom " +
                "FROM eleve e " +
                "LEFT JOIN classe c ON e.classe_id = c.id " +
                "LEFT JOIN professeur p ON e.professeur_id = p.id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Eleve e = new Eleve(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getInt("classe_id"),
                        rs.getString("telephone"),
                        rs.getInt("professeur_id")
                );

                e.setClasseNom(rs.getString("classe_nom"));

                String nomProf = rs.getString("prof_nom");
                String prenomProf = rs.getString("prof_prenom");

                if (nomProf != null) {
                    e.setProfesseurNom(nomProf + " " + prenomProf);
                } else {
                    e.setProfesseurNom("Aucun");
                }

                liste.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }

    // ✅ 🔥 MÉTHODE AJOUTÉE (corrige ton erreur)
    public List<Eleve> getElevesByProfesseur(int professeurId) {

        List<Eleve> liste = new ArrayList<>();

        String sql =
                "SELECT e.*, c.nom AS classe_nom " +
                "FROM eleve e " +
                "LEFT JOIN classe c ON e.classe_id = c.id " +
                "WHERE e.professeur_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, professeurId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Eleve e = new Eleve(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getInt("classe_id"),
                        rs.getString("telephone"),
                        rs.getInt("professeur_id")
                );

                e.setClasseNom(rs.getString("classe_nom"));

                liste.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }

    public boolean ajouterEleve(Eleve e) {

        String sql = "INSERT INTO eleve(nom, prenom, classe_id, telephone, professeur_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setInt(3, e.getClasse_id());
            ps.setString(4, e.getTelephone());
            ps.setInt(5, e.getProfesseur_id());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public void modifierEleve(Eleve e) {

        String sql = "UPDATE eleve SET nom=?, prenom=?, classe_id=?, telephone=?, professeur_id=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setInt(3, e.getClasse_id());
            ps.setString(4, e.getTelephone());
            ps.setInt(5, e.getProfesseur_id());
            ps.setInt(6, e.getId());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void supprimerEleve(int id) {

        String sql = "DELETE FROM eleve WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}