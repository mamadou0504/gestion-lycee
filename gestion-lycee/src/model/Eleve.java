package model;

public class Eleve {
//bon
    private int id;
    private String nom;
    private String prenom;
    private int classe_id;
    private String telephone;
    private int professeur_id;

    private String classeNom;
    private String professeurNom;

    public Eleve() {}

    // ✅ constructeur complet
    public Eleve(int id, String nom, String prenom, int classe_id, String telephone, int professeur_id) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.classe_id = classe_id;
        this.telephone = telephone;
        this.professeur_id = professeur_id;
    }

    // ✅ 🔥 CONSTRUCTEUR AJOUTÉ (corrige NoteController)
    public Eleve(int id, String nom, String prenom, int classe_id, String telephone) {
        this(id, nom, prenom, classe_id, telephone, 0);
    }

    // GETTERS
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public int getClasse_id() { return classe_id; }
    public String getTelephone() { return telephone; }
    public int getProfesseur_id() { return professeur_id; }
    public String getClasseNom() { return classeNom; }
    public String getProfesseurNom() { return professeurNom; }

    // SETTERS
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setClasse_id(int classe_id) { this.classe_id = classe_id; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setProfesseur_id(int professeur_id) { this.professeur_id = professeur_id; }
    public void setClasseNom(String classeNom) { this.classeNom = classeNom; }
    public void setProfesseurNom(String professeurNom) { this.professeurNom = professeurNom; }

    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}