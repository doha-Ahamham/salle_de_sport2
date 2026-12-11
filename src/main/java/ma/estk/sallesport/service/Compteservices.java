package ma.estk.sallesport.service;

import java.sql.SQLException;

import ma.estk.sallesport.dao.Comptedao;
import ma.estk.sallesport.model.Compte;

public class Compteservices {

    private Comptedao comptedao = new Comptedao();


    public Compte chercherParEmail(String email)
            throws SQLException {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                "L'email est obligatoire."
            );
        }

        return comptedao.chercherParEmail(email);
    }


    public Compte connecter(String email, String motDePasse)
            throws SQLException {

        if (email == null || email.isBlank()
                || motDePasse == null || motDePasse.isBlank()) {
            throw new IllegalArgumentException(
                "Email et mot de passe obligatoires."
            );
        }

        Compte compte = comptedao.chercherParEmail(email);

        if (compte != null &&
                compte.getMotdepasse().equals(motDePasse)) {
            return compte;
        }

        return null;
    }
}