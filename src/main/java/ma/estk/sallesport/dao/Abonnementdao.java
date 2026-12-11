package ma.estk.sallesport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.estk.sallesport.config.DBConnection;
import ma.estk.sallesport.model.Abonnement;

public class Abonnementdao {


    public boolean ajouter(Abonnement a) throws SQLException {

        String sql = "INSERT INTO abonnement "+ "(type, prix, date_debut, date_fin, id_adherent) "+ "VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, a.getType());
            ps.setDouble(2, a.getPrix());
            ps.setDate(3, java.sql.Date.valueOf(a.getDatedebut()));
            ps.setDate(4, java.sql.Date.valueOf(a.getDatefin()));
            ps.setInt(5, a.getIdmembres());

            return ps.executeUpdate() > 0;
        }
    }


    public List<Abonnement> afficherTous() throws SQLException {

        List<Abonnement> liste = new ArrayList<>();

        String sql = "SELECT * FROM abonnement";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Abonnement a = new Abonnement();

                a.setIdabonnement(rs.getInt("id_abonnement"));
                a.setType(rs.getString("type"));
                a.setPrix(rs.getDouble("prix"));
                a.setDatedebut(rs.getDate("date_debut").toLocalDate());
                a.setDatefin(rs.getDate("date_fin").toLocalDate());
                a.setIdmembres(rs.getInt("id_membres"));

                liste.add(a);
            }
        }

        return liste;
    }


    public boolean supprimer(int id) throws SQLException {

        String sql = "DELETE FROM abonnement WHERE id_abonnement = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
  
    }
    
    public boolean aUnAbonnementValide(int idmembres) throws SQLException {

        String sql = "SELECT COUNT(*) FROM abonnement "
                   + "WHERE id_membres = ? "
                   + "AND date_debut <= CURDATE() "
                   + "AND date_fin >= CURDATE()";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idmembres);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }
    
    
    
    
    
    
    
    
}