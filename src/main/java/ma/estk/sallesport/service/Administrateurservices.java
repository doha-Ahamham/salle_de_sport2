package ma.estk.sallesport.service;

import java.sql.SQLException;

import ma.estk.sallesport.dao.Administrateurdao;
import ma.estk.sallesport.model.Administrateur;

public class Administrateurservices {

    private Administrateurdao administrateurdao =
            new Administrateurdao();

    public Administrateur chercherParCompte(int idcompte)
            throws SQLException {

        if (idcompte <= 0) {
            throw new IllegalArgumentException(
                "Identifiant du compte invalide.");
        }

        return administrateurdao.chercherParCompte(idcompte);
    }
}