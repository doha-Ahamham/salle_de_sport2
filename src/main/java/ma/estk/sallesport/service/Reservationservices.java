package ma.estk.sallesport.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import ma.estk.sallesport.dao.Abonnementdao;
import ma.estk.sallesport.dao.Reservationdao;
import ma.estk.sallesport.dao.Seancedao;
import ma.estk.sallesport.model.Reservation;

public class Reservationservices {

    private Reservationdao reservationdao = new Reservationdao();
    private Abonnementdao abonnementdao = new Abonnementdao();
    private Seancedao seanceDAO = new Seancedao();

    public void ajouter(Reservation reservation) throws SQLException {

        if (reservation == null) {
            throw new IllegalArgumentException("Réservation obligatoire.");
        }

        if (reservation.getIdmembres() <= 0 || reservation.getIdseance() <= 0) {
            throw new IllegalArgumentException("Membre ou séance invalide.");
        }

        if (!abonnementdao.aUnAbonnementValide(reservation.getIdmembres())) {
            throw new IllegalArgumentException("Votre abonnement est expiré ou invalide.");
        }

        if (!seanceDAO.capaciteDisponible(reservation.getIdseance())) {
            throw new IllegalArgumentException("Cette séance est complète.");
        }

        if (reservationdao.dejaReservee(reservation.getIdmembres(), reservation.getIdseance())) {
            throw new IllegalArgumentException("Vous avez déjà réservé cette séance.");
        }

        if (reservation.getDatereservation() == null) {
            reservation.setDatereservation(LocalDateTime.now());
        }

        if (reservation.getStatut() == null || reservation.getStatut().isBlank()) {
            reservation.setStatut("EN_ATTENTE");
        }

        if (reservation.getPresence() == null || reservation.getPresence().isBlank()) {
            reservation.setPresence("NON_MARQUEE");
        }

        reservationdao.ajouter(reservation);
    }

    public List<Reservation> afficherParMembres(int idmembres) throws SQLException {
        if (idmembres <= 0) {
            throw new IllegalArgumentException("Membre invalide.");
        }
        return reservationdao.afficherParAdherent(idmembres);
    }

    public void supprimer(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }
        reservationdao.supprimer(id);
    }
}