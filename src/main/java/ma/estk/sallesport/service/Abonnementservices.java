package ma.estk.sallesport.service;

import java.sql.SQLException;
import java.util.List;
import ma.estk.sallesport.dao.Abonnementdao;
import ma.estk.sallesport.model.Abonnement;

public class Abonnementservices {

    private Abonnementdao abonnementdao = new Abonnementdao();

    public void ajouter(Abonnement abonnement) throws SQLException {

        if (abonnement == null) {
            throw new IllegalArgumentException("Abonnement obligatoire.");
        }

        if (abonnement.getType() == null || abonnement.getType().isBlank()) {
            throw new IllegalArgumentException("Le type est obligatoire.");
        }

        if (abonnement.getPrix() <= 0) {
            throw new IllegalArgumentException("Le prix doit être positif.");
        }

        if (abonnement.getDatedebut() == null || abonnement.getDatefin() == null) {
            throw new IllegalArgumentException("Les dates sont obligatoires.");
        }

        if (abonnement.getDatefin().isBefore(abonnement.getDatedebut())) {
            throw new IllegalArgumentException("La date de fin doit être après la date de début.");
        }

        if (abonnement.getIdmembres() <= 0) {
            throw new IllegalArgumentException("Adhérent invalide.");
        }

        abonnementdao.ajouter(abonnement);
    }

    public List<Abonnement> afficherTous() throws SQLException {
        return abonnementdao.afficherTous();
    }

    public void supprimer(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }

        abonnementdao.supprimer(id);
    }
}