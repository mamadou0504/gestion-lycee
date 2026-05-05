package model;

/*
 * Classe représentant une classe scolaire dans le système.
 * Elle correspond à la table "classe" dans la base de données.
 */

public class Classe {

    // Identifiant unique de la classe
    private int id;

    // Nom de la classe (ex : seconde, Premiere, Terminale S)
    private String nom;

    /*
     * Constructeur vide
     * Utilisé lorsque l'on crée un objet sans initialiser les valeurs
     */
    public Classe() {
    }

    /*
     * Constructeur avec paramètres
     * Permet d'initialiser les attributs lors de la création de l'objet
     */
    public Classe(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    /*
     * Getter pour l'identifiant de la classe
     */
    public int getId() {
        return id;
    }

    /*
     * Setter pour l'identifiant de la classe
     */
    public void setId(int id) {
        this.id = id;
    }

    /*
     * Getter pour le nom de la classe
     */
    public String getNom() {
        return nom;
    }

    /*
     * Setter pour le nom de la classe
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /*
     * Méthode toString()
     * Utile pour afficher la classe dans un ComboBox ou dans les logs
     */
    @Override
    public String toString() {
        return nom;
    }
}