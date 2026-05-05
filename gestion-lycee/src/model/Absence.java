package model;

import java.sql.Date;

/*
 * Classe représentant une absence d'un élève.
 * Elle correspond à la table "absence" dans la base de données.
 */

public class Absence {

    // Identifiant unique de l'absence
    private int id;

    // Identifiant de l'élève (clé étrangère vers la table eleve)
    private int eleve_id;

    // Date de l'absence
    private Date date_absence;

    // Motif de l'absence (maladie, retard, etc.)
    private String motif;

    /*
     * Constructeur vide
     */
    public Absence() {
    }

    /*
     * Constructeur avec paramètres
     */
    public Absence(int id, int eleve_id, Date date_absence, String motif) {
        this.id = id;
        this.eleve_id = eleve_id;
        this.date_absence = date_absence;
        this.motif = motif;
    }

    /*
     * Getter pour id
     */
    public int getId() {
        return id;
    }

    /*
     * Setter pour id
     */
    public void setId(int id) {
        this.id = id;
    }

    /*
     * Getter pour eleve_id
     */
    public int getEleve_id() {
        return eleve_id;
    }

    /*
     * Setter pour eleve_id
     */
    public void setEleve_id(int eleve_id) {
        this.eleve_id = eleve_id;
    }

    /*
     * Getter pour la date d'absence
     */
    public Date getDate_absence() {
        return date_absence;
    }

    /*
     * Setter pour la date d'absence
     */
    public void setDate_absence(Date date_absence) {
        this.date_absence = date_absence;
    }

    /*
     * Getter pour le motif
     */
    public String getMotif() {
        return motif;
    }

    /*
     * Setter pour le motif
     */
    public void setMotif(String motif) {
        this.motif = motif;
    }

    /*
     * Méthode toString()
     * Utile pour afficher les informations de l'absence
     */
    @Override
    public String toString() {
        return "Absence{" +
                "id=" + id +
                ", eleve_id=" + eleve_id +
                ", date_absence=" + date_absence +
                ", motif='" + motif + '\'' +
                '}';
    }
}