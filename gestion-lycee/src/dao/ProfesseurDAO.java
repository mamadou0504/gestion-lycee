package dao;

import model.Professeur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * Classe DAO permettant de gérer les opérations
 * sur la table "professeur".
 */

public class ProfesseurDAO {

    /*
     * Ajouter un professeur
     */
    public boolean ajouterProfesseur(Professeur professeur) {

        String sql = "INSERT INTO professeur(nom, prenom, specialite, telephone, email, matiere_id) VALUES(?,?,?,?,?,?)";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, professeur.getNom());
            ps.setString(2, professeur.getPrenom());
            ps.setString(3, professeur.getSpecialite());
            ps.setString(4, professeur.getTelephone());
            ps.setString(5, professeur.getEmail());
            ps.setInt(6, professeur.getMatiere_id());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    /*
     * Récupérer tous les professeurs
     */
    public List<Professeur> getAllProfesseurs() {

        List<Professeur> liste = new ArrayList<>();

        String sql = "SELECT * FROM professeur";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Professeur professeur = new Professeur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("specialite"),
                        rs.getString("telephone"),
                        rs.getString("email"),
                        rs.getInt("matiere_id")
                );

                liste.add(professeur);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return liste;
    }


    /*
     * Rechercher professeur par ID
     */
    public Professeur getProfesseurById(int id) {

        Professeur professeur = null;

        String sql = "SELECT * FROM professeur WHERE id=?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                professeur = new Professeur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("specialite"),
                        rs.getString("telephone"),
                        rs.getString("email"),
                        rs.getInt("matiere_id")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return professeur;
    }


    /*
     * Modifier un professeur
     */
    public boolean modifierProfesseur(Professeur professeur) {

        String sql = "UPDATE professeur SET nom=?, prenom=?, specialite=?, telephone=?, email=?, matiere_id=? WHERE id=?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, professeur.getNom());
            ps.setString(2, professeur.getPrenom());
            ps.setString(3, professeur.getSpecialite());
            ps.setString(4, professeur.getTelephone());
            ps.setString(5, professeur.getEmail());
            ps.setInt(6, professeur.getMatiere_id());
            ps.setInt(7, professeur.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    /*
     * Supprimer un professeur
     */
    public boolean supprimerProfesseur(int id) {

        String sql = "DELETE FROM professeur WHERE id=?";

        try {

            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            // 🔥 ERREUR CLE ETRANGERE
            if (e.getErrorCode() == 1451) {

                System.out.println("Suppression impossible : professeur lié.");

            } else {
                e.printStackTrace();
            }
        }

        return false;
    }
}