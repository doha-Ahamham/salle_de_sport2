package ma.estk.sallesport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.estk.sallesport.config.DBConnection;
import ma.estk.sallesport.model.Membres;

public class Membresdao {


    public boolean ajouter(Membres a, int idcompte)throws SQLException {

        String sql = "INSERT INTO membres "+ "(nom, prenom, age, telephone, email, poids, cne, id_compte) "+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, a.getNom());
            ps.setString(2, a.getPrenom());
            ps.setInt(3, a.getAge());
            ps.setString(4, a.getTelephone());
            ps.setString(5, a.getEmail());
            ps.setDouble(6, a.getPoids());
            ps.setString(7, a.getCne());
            ps.setInt(8, idcompte);

            return ps.executeUpdate() > 0;
        }
    }


    public List<Membres> afficherTous() throws SQLException {

        List<Membres> liste = new ArrayList<>();

        String sql = "SELECT * FROM membres";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Membres a = new Membres();

                a.setIdmembres(rs.getInt("id_membres"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                a.setAge(rs.getInt("age"));
                a.setTelephone(rs.getString("telephone"));
                a.setEmail(rs.getString("email"));
                a.setPoids(rs.getDouble("poids"));
                a.setCne(rs.getString("cne"));

                liste.add(a);
            }
        }

        return liste;
    }


    public boolean supprimer(int id) throws SQLException {

        String sql = "DELETE FROM membres WHERE id_membres = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
    
    
    public Membres chercherParIdcompte(int idcompte) throws SQLException {

        String sql = "SELECT * FROM membres WHERE id_compte = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idcompte);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Membres m = new Membres();

                    m.setIdmembres(rs.getInt("id_membres"));
                    m.setNom(rs.getString("nom"));
                    m.setPrenom(rs.getString("prenom"));
                    m.setAge(rs.getInt("age"));
                    m.setTelephone(rs.getString("telephone"));
                    m.setEmail(rs.getString("email"));
                    m.setPoids(rs.getDouble("poids"));
                    m.setCne(rs.getString("cne"));

                    return m;
                }
            }
        }

        return null;
    }
    
    public boolean ajouter(Membres m, int idcompte, Connection cn) throws SQLException {
        String sql = "INSERT INTO membres (nom, prenom, age, telephone, email, poids, cne, id_compte) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, m.getNom());
            ps.setString(2, m.getPrenom());
            ps.setInt(3, m.getAge());
            ps.setString(4, m.getTelephone());
            ps.setString(5, m.getEmail());
            ps.setDouble(6, m.getPoids());
            ps.setString(7, m.getCne());
            ps.setInt(8, idcompte);
            return ps.executeUpdate() > 0;
        }
    }

}