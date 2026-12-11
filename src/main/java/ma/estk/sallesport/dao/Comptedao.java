package ma.estk.sallesport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ma.estk.sallesport.config.DBConnection;
import ma.estk.sallesport.model.Compte;

public class Comptedao {


    public Compte chercherParEmail(String email)
            throws SQLException {

        String sql = "SELECT * FROM compte WHERE email = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Compte c = new Compte();

                    c.setIdcompte(rs.getInt("id_compte"));
                    c.setEmail(rs.getString("email"));
                    c.setMotdepasse(rs.getString("mot_de_passe"));
                    c.setRole(rs.getString("role"));

                    return c;
                }
            }
        }

        return null;
    }
    

    public int ajouter(Compte compte) throws SQLException {

        String sql = "INSERT INTO compte "+ "(email, mot_de_passe, role) "+ "VALUES (?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(
                     sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, compte.getEmail());
            ps.setString(2, compte.getMotdepasse());
            ps.setString(3, compte.getRole());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return -1;
    } 
    public int ajouter(Compte c, Connection cn) throws SQLException {
        String sql = "INSERT INTO compte (email, mot_de_passe, role) VALUES (?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getEmail());
            ps.setString(2, c.getMotdepasse());
            ps.setString(3, c.getRole());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    
    
    
    
    
    
    
}