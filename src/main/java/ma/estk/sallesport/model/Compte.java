package ma.estk.sallesport.model;

public class Compte {

    private int idcompte;
    private String email;
    private String motdepasse;
    private String role;

    public Compte() {
    }

    public Compte(int idcompte, String email, String motdepasse, String role) {
        this.idcompte = idcompte;
        this.email = email;
        this.motdepasse = motdepasse;
        this.role = role;
    }

    public int getIdcompte() {return idcompte;}

    public void setIdcompte(int idcompte) {this.idcompte = idcompte;}

    public String getEmail() {return email;}

    public void setEmail(String email) {this.email = email;}

    public String getMotdepasse() {return motdepasse;}

    public void setMotdepasse(String motdepasse) {this.motdepasse = motdepasse;}

    public String getRole() {return role;}

    public void setRole(String role) {this.role = role;}
}