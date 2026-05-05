package dao;

import model.Note;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {

    // =========================
    // GET ALL
    // =========================
    public List<Note> getAllNotes() {

        List<Note> liste = new ArrayList<>();

        String sql = "SELECT n.*, e.nom AS eleve_nom, c.nom AS classe_nom, " +
                "m.nom AS matiere_nom, p.nom AS prof_nom " +
                "FROM note n " +
                "JOIN eleve e ON n.eleve_id = e.id " +
                "JOIN classe c ON e.classe_id = c.id " +
                "JOIN matiere m ON n.matiere_id = m.id " +
                "JOIN professeur p ON n.professeur_id = p.id";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Note n = new Note(
                        rs.getInt("id"),
                        rs.getInt("eleve_id"),
                        rs.getInt("matiere_id"),
                        rs.getInt("professeur_id"),
                        rs.getDouble("note"),
                        rs.getDate("date_note"),
                        rs.getString("type_note"),
                        rs.getString("semestre")
                );

                n.setEleveNom(rs.getString("eleve_nom"));
                n.setClasseNom(rs.getString("classe_nom"));
                n.setMatiereNom(rs.getString("matiere_nom"));
                n.setProfesseurNom(rs.getString("prof_nom"));

                liste.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }

    // =========================
    // RECHERCHE
    // =========================
    public List<Note> rechercherParEleve(String mot) {

        List<Note> liste = new ArrayList<>();

        String sql = "SELECT n.*, e.nom AS eleve_nom, c.nom AS classe_nom, " +
                "m.nom AS matiere_nom, p.nom AS prof_nom " +
                "FROM note n " +
                "JOIN eleve e ON n.eleve_id = e.id " +
                "JOIN classe c ON e.classe_id = c.id " +
                "JOIN matiere m ON n.matiere_id = m.id " +
                "JOIN professeur p ON n.professeur_id = p.id " +
                "WHERE LOWER(e.nom) LIKE ? OR LOWER(e.prenom) LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + mot.toLowerCase() + "%");
            ps.setString(2, "%" + mot.toLowerCase() + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Note n = new Note(
                        rs.getInt("id"),
                        rs.getInt("eleve_id"),
                        rs.getInt("matiere_id"),
                        rs.getInt("professeur_id"),
                        rs.getDouble("note"),
                        rs.getDate("date_note"),
                        rs.getString("type_note"),
                        rs.getString("semestre")
                );

                n.setEleveNom(rs.getString("eleve_nom"));
                n.setClasseNom(rs.getString("classe_nom"));
                n.setMatiereNom(rs.getString("matiere_nom"));
                n.setProfesseurNom(rs.getString("prof_nom"));

                liste.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }

    // =========================
    // MOYENNE LYCÉE (avec coefficient)
    // =========================
    public double calculMoyenneLycee(int eleveId) {

        double somme = 0;
        double totalCoef = 0;

        String sql = "SELECT n.note, m.coefficient FROM note n " +
                     "JOIN matiere m ON n.matiere_id = m.id " +
                     "WHERE n.eleve_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, eleveId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                double note = rs.getDouble("note");
                int coef = rs.getInt("coefficient");

                somme += note * coef;
                totalCoef += coef;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return totalCoef == 0 ? 0 : somme / totalCoef;
    }

    // =========================
    // CRUD
    // =========================
    public void ajouterNote(Note n) {
        String sql = "INSERT INTO note (eleve_id, matiere_id, professeur_id, note, date_note, type_note, semestre) VALUES (?,?,?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, n.getEleve_id());
            ps.setInt(2, n.getMatiere_id());
            ps.setInt(3, n.getProfesseur_id());
            ps.setDouble(4, n.getNote());
            ps.setDate(5, n.getDate_note());
            ps.setString(6, n.getTypeNote());
            ps.setString(7, n.getSemestre());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void modifierNote(Note n) {
        String sql = "UPDATE note SET eleve_id=?, matiere_id=?, professeur_id=?, note=?, date_note=?, type_note=?, semestre=? WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, n.getEleve_id());
            ps.setInt(2, n.getMatiere_id());
            ps.setInt(3, n.getProfesseur_id());
            ps.setDouble(4, n.getNote());
            ps.setDate(5, n.getDate_note());
            ps.setString(6, n.getTypeNote());
            ps.setString(7, n.getSemestre());
            ps.setInt(8, n.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void supprimerNote(int id) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM note WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}