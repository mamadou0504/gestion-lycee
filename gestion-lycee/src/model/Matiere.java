package model;

/*bon
 * Classe représentant une matière scolaire.
 * Elle correspond à la table "matiere" dans la base de données.
 */

public class Matiere {

    // Identifiant unique de la matière
    private int id;

    // Nom de la matière
    private String nom;

    // Coefficient de la matière
    private int coefficient;

    /*
     * Constructeur vide
     */
    public Matiere() {
    }

    /*
     * Constructeur avec paramètres
     */
    public Matiere(int id, String nom, int coefficient) {
        this.id = id;
        this.nom = nom;
        this.coefficient = coefficient;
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
     * Getter pour nom
     */
    public String getNom() {
        return nom;
    }

    /*
     * Setter pour nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /*
     * Getter pour coefficient
     */
    public int getCoefficient() {
        return coefficient;
    }

    /*
     * Setter pour coefficient
     */
    public void setCoefficient(int coefficient) {
        this.coefficient = coefficient;
    }

    /*
     * toString()
     * Très important pour l'affichage dans ComboBox
     */
    @Override
    public String toString() {
        return nom;
    }

}