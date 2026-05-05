package model;

/*
 * Classe représentant un professeur dans le système.
 * Elle correspond à la table "professeur" dans la base de données.
 */

public class Professeur {

    // Identifiant du professeur
    private int id;

    // Nom
    private String nom;

    // Prénom
    private String prenom;

    // Spécialité
    private String specialite;

    // Téléphone
    private String telephone;

    // Email
    private String email;

    // Matière enseignée (clé étrangère)
    private int matiere_id;

    /*
     * Constructeur vide
     */
    public Professeur() {
    }

    /*
     * Constructeur complet
     */
    public Professeur(int id, String nom, String prenom,
                      String specialite, String telephone,
                      String email, int matiere_id) {

        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.telephone = telephone;
        this.email = email;
        this.matiere_id = matiere_id;
    }

    // Getter et Setter ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    // Getter et Setter NOM
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }


    // Getter et Setter PRENOM
    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


    // Getter et Setter SPECIALITE
    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }


    // Getter et Setter TELEPHONE
    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }


    // Getter et Setter EMAIL
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    // Getter et Setter MATIERE_ID
    public int getMatiere_id() {
        return matiere_id;
    }

    public void setMatiere_id(int matiere_id) {
        this.matiere_id = matiere_id;
    }


    /*
     * Méthode toString()
     */
    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}