package ma.estk.sallesport.config;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection cn = DBConnection.getConnection();

            if (cn != null) {
                System.out.println("Connexion MySQL réussie !");
                cn.close();
            }

        } catch (Exception e) {
            System.out.println("Erreur de connexion !");
            e.printStackTrace();
        }
    }
}