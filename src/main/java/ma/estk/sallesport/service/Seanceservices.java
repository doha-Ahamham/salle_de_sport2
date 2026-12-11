package ma.estk.sallesport.service;

import java.sql.SQLException;
import java.util.List;
import java.time.LocalDate;

import ma.estk.sallesport.dao.Seancedao;
import ma.estk.sallesport.model.Seance;

public class Seanceservices {

    private Seancedao seancedao = new Seancedao();

    public void ajouter(Seance seance) throws SQLException {

        if (seance == null) {
            throw new IllegalArgumentException("Les informations de la séance sont obligatoires.");
        }

        if (seance.getDate() == null || seance.getHeuredebut() == null
                || seance.getHeurefin() == null) {
            throw new IllegalArgumentException("La date et les heures sont obligatoires.");
        }

        if (seance.getDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La date de la séance doit être valide.");
        }

        if (!seance.getHeurefin().isAfter(seance.getHeuredebut())) {
            throw new IllegalArgumentException("L'heure de fin doit être après l'heure de début.");
        }

        if (seance.getCapacite() <= 0) {
            throw new IllegalArgumentException("La capacité doit être positive.");
        }

        seancedao.ajouter(seance);
    }

    public List<Seance> afficherToutes() throws SQLException {
        return seancedao.afficherToutes();
    }

    public void supprimer(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }

        seancedao.supprimer(id);
    }
    
    public List<Seance> rechercher(String motCle, Integer idcoach) throws SQLException {
        return seancedao.rechercher(motCle, idcoach);
    }

}