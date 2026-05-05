package model;

public class Utilisateur {

    private int id;
    private String username;
    private String password;
    private String role;

    private Integer eleveId;      
    private Integer professeurId;  

    public Utilisateur() {}

    public Utilisateur(int id, String username, String password, String role,
                       Integer eleveId, Integer professeurId) {

        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.eleveId = eleveId;
        this.professeurId = professeurId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Integer getEleveId() { return eleveId; }
    public void setEleveId(Integer eleveId) { this.eleveId = eleveId; }

    // 🔥 PROFESSEUR
    public Integer getProfesseurId() { return professeurId; }
    public void setProfesseurId(Integer professeurId) { this.professeurId = professeurId; }
}