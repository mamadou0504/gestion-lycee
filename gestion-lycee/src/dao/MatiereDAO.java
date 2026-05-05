package dao;

import model.Matiere;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

/*

* Classe DAO permettant de gérer les opérations
* sur la table "matiere"
  */

public class MatiereDAO {

/*
 * Ajouter une matière
 */
public boolean ajouterMatiere(Matiere matiere) {

    String sql = "INSERT INTO matiere(nom, coefficient) VALUES(?, ?)";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, matiere.getNom());
        ps.setInt(2, matiere.getCoefficient());

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        e.printStackTrace();
    }

    return false;
}

/*
 * Récupérer toutes les matières
 */
public List<Matiere> getAllMatieres() {

    List<Matiere> liste = new ArrayList<>();

    String sql = "SELECT * FROM matiere";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Matiere matiere = new Matiere(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getInt("coefficient")
            );

            liste.add(matiere);
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return liste;
}

/*
 * Modifier une matière
 */
public boolean modifierMatiere(Matiere matiere) {

    String sql = "UPDATE matiere SET nom=?, coefficient=? WHERE id=?";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, matiere.getNom());
        ps.setInt(2, matiere.getCoefficient());
        ps.setInt(3, matiere.getId());

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        e.printStackTrace();
    }

    return false;
}

/*
 * Supprimer une matière
 */
public boolean supprimerMatiere(int id) {

    String sql = "DELETE FROM matiere WHERE id=?";

    try {

        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setInt(1, id);

        int lignes = ps.executeUpdate();

        return lignes > 0;

    }
    catch (SQLIntegrityConstraintViolationException e) {

        // Message propre dans la console
        System.out.println("Impossible supprimer une matiere enseignee par un professeur.");

        return false;

    }
    catch (Exception e) {

        // Message simple au lieu du long code rouge
        System.out.println("Erreur lors de la suppression de la matiere.");

        return false;
    }
}

}
