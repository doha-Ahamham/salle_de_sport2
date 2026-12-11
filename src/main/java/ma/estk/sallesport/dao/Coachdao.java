package ma.estk.sallesport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.estk.sallesport.config.DBConnection;
import ma.estk.sallesport.model.Coach;

public class Coachdao {

	
    public boolean ajouter(Coach c) throws SQLException {

        String sql = "INSERT INTO coach "+ "(nom, prenom, telephone, specialite) "+ "VALUES (?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getTelephone());
            ps.setString(4, c.getSpecialite());

            return ps.executeUpdate() > 0;
        }
    }

    
    public List<Coach> afficherTous() throws SQLException {

        List<Coach> liste = new ArrayList<>();

        String sql = "SELECT * FROM coach";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Coach c = new Coach();

                c.setIdcoach(rs.getInt("id_coach"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setTelephone(rs.getString("telephone"));
                c.setSpecialite(rs.getString("specialite"));

                liste.add(c);
            }
        }

        return liste;
    }


    public boolean supprimer(int id) throws SQLException {

        String sql = "DELETE FROM coach WHERE id_coach = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}