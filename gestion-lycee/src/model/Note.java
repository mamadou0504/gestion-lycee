package model;

import java.sql.Date;

public class Note {

    private int id;
    private int eleve_id;
    private int matiere_id;
    private int professeur_id;
    private double note;
    private Date date_note;
    private String typeNote;
    private String semestre;

    // 🔥 pour affichage
    private String eleveNom;
    private String classeNom;
    private String matiereNom;
    private String professeurNom;

    public Note(int id, int eleve_id, int matiere_id, int professeur_id,
                double note, Date date_note, String typeNote, String semestre) {

        this.id = id;
        this.eleve_id = eleve_id;
        this.matiere_id = matiere_id;
        this.professeur_id = professeur_id;
        this.note = note;
        this.date_note = date_note;
        this.typeNote = typeNote;
        this.semestre = semestre;
    }

    // ===== GETTERS =====
    public int getId() { return id; }
    public int getEleve_id() { return eleve_id; }
    public int getMatiere_id() { return matiere_id; }
    public int getProfesseur_id() { return professeur_id; }
    public double getNote() { return note; }
    public Date getDate_note() { return date_note; }
    public String getTypeNote() { return typeNote; }
    public String getSemestre() { return semestre; }

    public String getEleveNom() { return eleveNom; }
    public String getClasseNom() { return classeNom; }
    public String getMatiereNom() { return matiereNom; }
    public String getProfesseurNom() { return professeurNom; }

    // ===== SETTERS =====
    public void setEleve_id(int eleve_id) { this.eleve_id = eleve_id; }
    public void setMatiere_id(int matiere_id) { this.matiere_id = matiere_id; }
    public void setProfesseur_id(int professeur_id) { this.professeur_id = professeur_id; }
    public void setNote(double note) { this.note = note; }
    public void setDate_note(Date date_note) { this.date_note = date_note; }
    public void setTypeNote(String typeNote) { this.typeNote = typeNote; }
    public void setSemestre(String semestre) { this.semestre = semestre; }

    public void setEleveNom(String eleveNom) { this.eleveNom = eleveNom; }
    public void setClasseNom(String classeNom) { this.classeNom = classeNom; }
    public void setMatiereNom(String matiereNom) { this.matiereNom = matiereNom; }
    public void setProfesseurNom(String professeurNom) { this.professeurNom = professeurNom; }
}