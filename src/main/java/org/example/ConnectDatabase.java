package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDatabase {
    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String user = "postgres";
    private final String password = "tahmjlBD";

    public Connection connection() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connexion OK !");
        }
        catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return connection;
    }
}
