package com.baticonnect.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/baticonnect_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Douaa24";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL introuvable.", e);
        }
    }

    // ✅ CETTE MÉTHODE EST OBLIGATOIRE POUR VOTRE MAIN.JAVA
    public static void closePool() {
        System.out.println("Fermeture de la connexion DB.");
    }
}