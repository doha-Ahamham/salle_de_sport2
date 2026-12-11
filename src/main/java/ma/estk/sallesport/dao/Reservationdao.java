package ma.estk.sallesport.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import ma.estk.sallesport.config.DBConnection;
import ma.estk.sallesport.model.Reservation;

public class Reservationdao {

    public boolean ajouter(Reservation r) throws SQLException {

        String sql = "INSERT INTO reservation "
                + "(id_membres, id_seance, avec_coach, "
                + "statut, presence, date_reservation) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, r.getIdmembres());
            ps.setInt(2, r.getIdseance());
            ps.setBoolean(3, false);
            ps.setString(4, r.getStatut());
            ps.setString(5, r.getPresence());

            Timestamp ts = (r.getDatereservation() != null)
                    ? Timestamp.valueOf(r.getDatereservation())
                    : new Timestamp(System.currentTimeMillis());
            ps.setTimestamp(6, ts);

            return ps.executeUpdate() > 0;
        }
    }

    public List<Reservation> afficherParAdherent(int idMembres)
            throws SQLException {

        List<Reservation> liste = new ArrayList<>();

        String sql = "SELECT r.*, s.nom_seance, s.date_seance, s.heure_debut, s.heure_fin "
                   + "FROM reservation r "
                   + "JOIN seance s ON r.id_seance = s.id_seance "
                   + "WHERE r.id_membres = ? "
                   + "ORDER BY s.date_seance ASC, s.heure_debut ASC";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idMembres);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Reservation r = new Reservation();

                    r.setIdreservation(rs.getInt("id_reservation"));
                    r.setIdmembres(rs.getInt("id_membres"));
                    r.setIdseance(rs.getInt("id_seance"));
                    r.setAveccoach(rs.getBoolean("avec_coach"));
                    r.setStatut(rs.getString("statut"));
                    r.setPresence(rs.getString("presence"));

                    Timestamp ts = rs.getTimestamp("date_reservation");
                    if (ts != null) {
                        r.setDatereservation(ts.toLocalDateTime());
                    }

                    r.setNomSeance(rs.getString("nom_seance"));

                    Date dSeance = rs.getDate("date_seance");
                    if (dSeance != null) {
                        r.setDateSeance(dSeance.toLocalDate());
                    }

                    Time hDebut = rs.getTime("heure_debut");
                    if (hDebut != null) {
                        r.setHeureDebut(hDebut.toLocalTime());
                    }

                    Time hFin = rs.getTime("heure_fin");
                    if (hFin != null) {
                        r.setHeureFin(hFin.toLocalTime());
                    }

                    liste.add(r);
                }
            }
        }

        return liste;
    }

    public boolean supprimer(int id) throws SQLException {

        String sql = "DELETE FROM reservation WHERE id_reservation = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean dejaReservee(int idmembres, int idseance) throws SQLException {

        String sql = "SELECT COUNT(*) FROM reservation "
                   + "WHERE id_membres = ? AND id_seance = ? "
                   + "AND statut <> 'ANNULEE'";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idmembres);
            ps.setInt(2, idseance);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }
}