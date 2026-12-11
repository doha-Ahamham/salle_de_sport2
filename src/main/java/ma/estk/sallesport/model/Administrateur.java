package ma.estk.sallesport.model;

public class Administrateur {

    private int idadmin;
    private String nom;
    private String prenom;
    private int idcompte;

    public Administrateur() {
    }

    public Administrateur(int idadmin, String nom, String prenom, int idcompte) {
        this.idadmin = idadmin;
        this.nom = nom;
        this.prenom = prenom;
        this.idcompte = idcompte;
    }

    public int getIdadmin() {return idadmin;}

    public void setIdadmin(int idadmin) {this.idadmin = idadmin;}

    public String getNom() {return nom;}

    public void setNom(String nom) {this.nom = nom;}

    public String getPrenom() {return prenom;}

    public void setPrenom(String prenom) {this.prenom = prenom;}

    public int getIdcompte() {return idcompte;}

    public void setIdcompte(int idcompte) {this.idcompte = idcompte;}
}