package ma.estk.sallesport.model;

import java.time.LocalDateTime;

public class Reservation {

    private int idreservation;
    private int idmembres;
    private int idseance;
    private Integer idcoach;
    private boolean aveccoach;
    private String statut;
    private String presence;
    private LocalDateTime datereservation;

    public Reservation() {
    }

    public Reservation(int idreservation, int idmembres, int idseance, Integer idcoach, boolean aveccoach, String statut, String presence, LocalDateTime datereservation) {
        this.idreservation = idreservation;
        this.idmembres = idmembres;
        this.idseance = idseance;
        this.idcoach = idcoach;
        this.aveccoach = aveccoach;
        this.statut = statut;
        this.presence = presence;
        this.datereservation = datereservation;
    }

    public int getIdreservation() {
        return idreservation;
    }

    public void setIdreservation(int idreservation) {
        this.idreservation = idreservation;
    }

    public int getIdmembres() {
        return idmembres;
    }

    public void setIdmembres(int idmembres) {
        this.idmembres = idmembres;
    }

    public int getIdseance() {
        return idseance;
    }

    public void setIdseance(int idseance) {
        this.idseance = idseance;
    }

    public Integer getIdcoach() {
        return idcoach;
    }

    public void setIdcoach(Integer idcoach) {
        this.idcoach = idcoach;
    }

    public boolean isAveccoach() {
        return aveccoach;
    }

    public void setAveccoach(boolean aveccoach) {
        this.aveccoach = aveccoach;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getPresence() {
        return presence;
    }

    public void setPresence(String presence) {
        this.presence = presence;
    }

    public LocalDateTime getDatereservation() {
        return datereservation;
    }

    public void setDatereservation(LocalDateTime datereservation) {
        this.datereservation = datereservation;
    }
    private String nomSeance;
    private java.time.LocalDate dateSeance;
    private java.time.LocalTime heureDebut;
    private java.time.LocalTime heureFin;

    public String getNomSeance() {
        return nomSeance;
    }

    public void setNomSeance(String nomSeance) {
        this.nomSeance = nomSeance;
    }

    public java.time.LocalDate getDateSeance() {
        return dateSeance;
    }

    public void setDateSeance(java.time.LocalDate dateSeance) {
        this.dateSeance = dateSeance;
    }

    public java.time.LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(java.time.LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public java.time.LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(java.time.LocalTime heureFin) {
        this.heureFin = heureFin;
    }
}