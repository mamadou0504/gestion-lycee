package model;

import java.sql.Date;

/*
 * Classe représentant un paiement effectué par un élève.
 * Elle correspond à la table "paiement" dans la base de données.
 */

public class Paiement {

    // Identifiant unique du paiement
    private int id;

    // Identifiant de l'élève (clé étrangère vers la table eleve)
    private int eleve_id;

    // Montant du paiement
    private double montant;

    // Date du paiement
    private Date date_paiement;

    /*
     * Constructeur vide
     */
    public Paiement() {
    }

    /*
     * Constructeur avec paramètres
     */
    public Paiement(int id, int eleve_id, double montant, Date date_paiement) {
        this.id = id;
        this.eleve_id = eleve_id;
        this.montant = montant;
        this.date_paiement = date_paiement;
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
     * Getter pour le montant
     */
    public double getMontant() {
        return montant;
    }

    /*
     * Setter pour le montant
     */
    public void setMontant(double montant) {
        this.montant = montant;
    }

    /*
     * Getter pour la date du paiement
     */
    public Date getDate_paiement() {
        return date_paiement;
    }

    /*
     * Setter pour la date du paiement
     */
    public void setDate_paiement(Date date_paiement) {
        this.date_paiement = date_paiement;
    }

    /*
     * Méthode toString()
     * Utile pour afficher les informations du paiement
     */
    @Override
    public String toString() {
        return "Paiement{" +
                "id=" + id +
                ", eleve_id=" + eleve_id +
                ", montant=" + montant +
                ", date_paiement=" + date_paiement +
                '}';
    }
}