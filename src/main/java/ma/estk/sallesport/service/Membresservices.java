package ma.estk.sallesport.service;

import java.sql.SQLException;
import java.util.List;

import ma.estk.sallesport.dao.Membresdao;
import ma.estk.sallesport.model.Compte;
import ma.estk.sallesport.model.Membres;

public class Membresservices {

    private Membresdao membresdao = new Membresdao();


    public boolean ajouter(Membres a, int idcompte)
            throws SQLException {

        if (a == null) {
            throw new IllegalArgumentException(
                "Les informations sont obligatoires."
            );
        }

        if (a.getNom() == null || a.getNom().isBlank()
                || a.getPrenom() == null || a.getPrenom().isBlank()) {
            throw new IllegalArgumentException(
                "Nom et prenom obligatoires."
            );
        }

        if (a.getAge() <= 0 || a.getPoids() <= 0) {
            throw new IllegalArgumentException(
                "Age et poids invalides."
            );
        }

        return membresdao.ajouter(a, idcompte);
    }


    public List<Membres> afficherTous() throws SQLException {
        return membresdao.afficherTous();
    }


    public boolean supprimer(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        return membresdao.supprimer(id);
    }
    
    
    public Membres chercherParIdcompte(int idcompte)
            throws SQLException {

        if (idcompte <= 0) {
            throw new IllegalArgumentException("ID compte invalide.");
        }

        return membresdao.chercherParIdcompte(idcompte);
    }
    public void inscrireMembre(Compte compte, Membres membre) throws SQLException {
        if (compte == null || membre == null) {
            throw new IllegalArgumentException("Données d'inscription obligatoires.");
        }
        if (membre.getNom() == null || membre.getNom().isBlank() ||
            membre.getPrenom() == null || membre.getPrenom().isBlank() ||
            compte.getEmail() == null || compte.getEmail().isBlank() ||
            compte.getMotdepasse() == null || compte.getMotdepasse().isBlank()) {
            throw new IllegalArgumentException("Tous les champs obligatoires doivent être remplis.");
        }

        ma.estk.sallesport.dao.Comptedao comptedao = new ma.estk.sallesport.dao.Comptedao();
        
        try (java.sql.Connection cn = ma.estk.sallesport.config.DBConnection.getConnection()) {
            cn.setAutoCommit(false); 
            try {
                int idcompte = comptedao.ajouter(compte, cn);
                if (idcompte <= 0) {
                    throw new SQLException("Échec de création du compte.");
                }
                membresdao.ajouter(membre, idcompte, cn);
                
                cn.commit(); 
            } catch (Exception e) {
                cn.rollback(); 
                throw e;
            } finally {
                cn.setAutoCommit(true);
            }
        }
    }

}