package ma.estk.sallesport.model;

public class Coach {

    private int idcoach;
    private String nom;
    private String prenom;
    private String telephone;
    private String specialite;

    public Coach() {
    }

    public Coach(int idcoach, String nom, String prenom, String telephone, String specialite) {
        this.idcoach = idcoach;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.specialite = specialite;
    }

    public int getIdcoach() {return idcoach;}

    public void setIdcoach(int idcoach) {this.idcoach = idcoach;}

    public String getNom() {return nom;}

    public void setNom(String nom) {this.nom = nom;}

    public String getPrenom() {return prenom;}

    public void setPrenom(String prenom) {this.prenom = prenom;}

    public String getTelephone() {return telephone;}

    public void setTelephone(String telephone) {this.telephone = telephone;}

    public String getSpecialite() {return specialite;}

    public void setSpecialite(String specialite) {this.specialite = specialite;}
}