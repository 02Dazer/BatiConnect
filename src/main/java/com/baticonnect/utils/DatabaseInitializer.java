package com.baticonnect.utils;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void initialize() {
        // Code simplifié pour éviter les erreurs si vous avez déjà créé la base
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("✅ Connexion BDD testée avec succès.");
        } catch (Exception e) {
            System.err.println("⚠️ Erreur connexion BDD: " + e.getMessage());
        }
    }
}