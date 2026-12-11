package ma.estk.sallesport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.estk.sallesport.config.DBConnection;
import ma.estk.sallesport.model.Seance;

public class Seancedao {

    public boolean ajouter(Seance s) throws SQLException {

        String sql = "INSERT INTO seance "
                + "(nom_seance, description, date_seance, heure_debut, heure_fin, capacite, id_coach) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, s.getNomseance());
            ps.setString(2, s.getDescription());
            ps.setDate(3, java.sql.Date.valueOf(s.getDate()));
            ps.setTime(4, java.sql.Time.valueOf(s.getHeuredebut()));
            ps.setTime(5, java.sql.Time.valueOf(s.getHeurefin()));
            ps.setInt(6, s.getCapacite());

            if (s.getIdcoach() == null) {
                ps.setNull(7, java.sql.Types.INTEGER);
            } else {
                ps.setInt(7, s.getIdcoach());
            }

            return ps.executeUpdate() > 0;
        }
    }

    public List<Seance> afficherToutes() throws SQLException {

        List<Seance> liste = new ArrayList<>();

        String sql = "SELECT * FROM seance";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Seance s = new Seance();

                s.setIdseance(rs.getInt("id_seance"));
                s.setNomseance(rs.getString("nom_seance"));
                s.setDescription(rs.getString("description"));
                s.setDate(rs.getDate("date_seance").toLocalDate());
                s.setHeuredebut(rs.getTime("heure_debut").toLocalTime());
                s.setHeurefin(rs.getTime("heure_fin").toLocalTime());
                s.setCapacite(rs.getInt("capacite"));

                int idcoach = rs.getInt("id_coach");

                if (rs.wasNull()) {
                    s.setIdcoach(null);
                } else {
                    s.setIdcoach(idcoach);
                }

                liste.add(s);
            }
        }

        return liste;
    }

    public boolean supprimer(int id) throws SQLException {

        String sql = "DELETE FROM seance WHERE id_seance = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean capaciteDisponible(int idseance) throws SQLException {

        String sql = "SELECT s.capacite - COUNT(r.id_reservation) AS places "
                + "FROM seance s "
                + "LEFT JOIN reservation r ON s.id_seance = r.id_seance "
                + "AND r.statut <> 'ANNULEE' "
                + "WHERE s.id_seance = ? "
                + "GROUP BY s.id_seance, s.capacite";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idseance);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("places") > 0;
                }
            }
        }

        return false;
    }
    
    
    
    
    
    public List<Seance> rechercher(String motCle, Integer idCoach) throws SQLException {
        List<Seance> liste = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM seance WHERE 1=1");

        if (motCle != null && !motCle.trim().isEmpty()) {
            sql.append(" AND nom_seance LIKE ?");
        }
        if (idCoach != null && idCoach > 0) {
            sql.append(" AND id_coach = ?");
        }
        sql.append(" ORDER BY date_seance DESC, heure_debut ASC");

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql.toString())) {

            int index = 1;
            if (motCle != null && !motCle.trim().isEmpty()) {
                ps.setString(index++, "%" + motCle.trim() + "%");
            }
            if (idCoach != null && idCoach > 0) {
                ps.setInt(index++, idCoach);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Seance s = new Seance();
                    s.setIdseance(rs.getInt("id_seance"));
                    s.setNomseance(rs.getString("nom_seance"));
                    s.setDescription(rs.getString("description"));
                    s.setDate(rs.getDate("date_seance").toLocalDate());
                    s.setHeuredebut(rs.getTime("heure_debut").toLocalTime());
                    s.setHeurefin(rs.getTime("heure_fin").toLocalTime());
                    s.setCapacite(rs.getInt("capacite"));

                    int coachId = rs.getInt("id_coach");
                    s.setIdcoach(rs.wasNull() ? null : coachId);

                    liste.add(s);
                }
            }
        }
        return liste;
    }

}