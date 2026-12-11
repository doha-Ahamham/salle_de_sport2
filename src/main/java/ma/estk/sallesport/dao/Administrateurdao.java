package ma.estk.sallesport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ma.estk.sallesport.config.DBConnection;
import ma.estk.sallesport.model.Administrateur;

public class Administrateurdao {

	
    public Administrateur chercherParCompte(int idcompte)
            throws SQLException {

        String sql = "SELECT * FROM administrateur WHERE id_compte = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idcompte);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Administrateur a = new Administrateur();

                    a.setIdadmin(rs.getInt("id_admin"));
                    a.setNom(rs.getString("nom"));
                    a.setPrenom(rs.getString("prenom"));
                    a.setIdcompte(rs.getInt("id_compte"));

                    return a;
                }
            }
        }

        return null;
    }
}