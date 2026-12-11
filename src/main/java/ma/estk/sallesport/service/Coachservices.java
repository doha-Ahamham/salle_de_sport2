package ma.estk.sallesport.service;

import java.sql.SQLException;
import java.util.List;

import ma.estk.sallesport.dao.Coachdao;
import ma.estk.sallesport.model.Coach;

public class Coachservices {

    private Coachdao coachdao = new Coachdao();

    public void ajouter(Coach coach) throws SQLException {

        if (coach == null) {
            throw new IllegalArgumentException("Les informations du coach sont obligatoires.");
        }

        if (coach.getNom() == null || coach.getNom().isBlank()
                || coach.getPrenom() == null || coach.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le nom et le prénom sont obligatoires.");
        }

        coachdao.ajouter(coach);
    }

    public List<Coach> afficherTous() throws SQLException {
        return coachdao.afficherTous();
    }

    public void supprimer(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }

        coachdao.supprimer(id);
    }
}