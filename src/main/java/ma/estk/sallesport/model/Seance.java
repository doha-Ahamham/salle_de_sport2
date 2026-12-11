package ma.estk.sallesport.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Seance {

    private int idseance;
    private String nomseance;
    private String description;
    private LocalDate date;
    private LocalTime heuredebut;
    private LocalTime heurefin;
    private int capacite;
    private Integer idcoach;

    public Seance() {
    }

    public int getIdseance() {
        return idseance;
    }

    public void setIdseance(int idseance) {
        this.idseance = idseance;
    }

    public String getNomseance() {
        return nomseance;
    }

    public void setNomseance(String nomseance) {
        this.nomseance = nomseance;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getHeuredebut() {
        return heuredebut;
    }

    public void setHeuredebut(LocalTime heuredebut) {
        this.heuredebut = heuredebut;
    }

    public LocalTime getHeurefin() {
        return heurefin;
    }

    public void setHeurefin(LocalTime heurefin) {
        this.heurefin = heurefin;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public Integer getIdcoach() {
        return idcoach;
    }

    public void setIdcoach(Integer idcoach) {
        this.idcoach = idcoach;
    }
}