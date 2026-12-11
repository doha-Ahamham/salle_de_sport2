package ma.estk.sallesport.model;

import java.time.LocalDate;

public class Abonnement {

    private int idabonnement;
    private String type;
    private double prix;
    private LocalDate datedebut;
    private LocalDate datefin;
    private int idmembres;

    public Abonnement() {
    }

    public Abonnement(int idabonnement, String type, double prix, LocalDate datedebut, LocalDate datefin, int idmembres) {
        this.idabonnement = idabonnement;
        this.type = type;
        this.prix = prix;
        this.datedebut = datedebut;
        this.datefin = datefin;
        this.idmembres = idmembres;
    }

    public int getIdabonnement() {return idabonnement;}

    public void setIdabonnement(int idabonnement) {this.idabonnement = idabonnement;}

    public String getType() {return type;}

    public void setType(String type) {this.type = type;}

    public double getPrix() {return prix;}

    public void setPrix(double prix) {this.prix = prix;}

    public LocalDate getDatedebut() {return datedebut;}

    public void setDatedebut(LocalDate datedebut) {this.datedebut = datedebut;}

    public LocalDate getDatefin() {return datefin;}

    public void setDatefin(LocalDate datefin) {this.datefin = datefin;}

    public int getIdmembres() {return idmembres;}

    public void setIdmembres(int idmembres) {this.idmembres = idmembres;}
}