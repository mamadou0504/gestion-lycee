package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Classe de connexion UNIQUE (Singleton)
 */
public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3307/gestion_scolaire";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // 🔥 UNE seule connexion partagée
    private static Connection connection;

    /*
     * Méthode pour obtenir la connexion (réutilisée)
     */
    public static Connection getConnection() {

        try {

            // Si aucune connexion ou fermée → on en crée UNE seule
            if (connection == null || connection.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                connection = DriverManager.getConnection(URL, USER, PASSWORD);

                System.out.println("Connexion UNIQUE à la base réussie !");
            }

        } catch (ClassNotFoundException e) {

            System.out.println("Driver MySQL introuvable !");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Erreur de connexion !");
            e.printStackTrace();
        }

        return connection;
    }

    /*
     * Fermer la connexion (à la fin de l'application seulement)
     */
    public static void closeConnection() {

        try {

            if (connection != null && !connection.isClosed()) {

                connection.close();
                System.out.println("Connexion fermée.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}