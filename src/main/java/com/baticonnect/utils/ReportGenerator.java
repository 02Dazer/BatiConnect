package com.baticonnect.utils;

import com.baticonnect.services.DocumentService; // Changed from ReportService
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportGenerator {

    public static void main(String[] args) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = "Rapport_BatiConnect_" + timestamp + ".pdf";
        String outputPath = System.getProperty("user.home") + "\\Desktop\\" + fileName;

        System.out.println("=== GÉNÉRATION DU RAPPORT BATICONNECT ===");
        System.out.println("Fichier de sortie: " + outputPath);
        System.out.println("Début de la génération...");

        try {
            // Using the simpler overloaded method we added to DocumentService
            DocumentService.generateProjectReport(outputPath);
            System.out.println("✅ Rapport généré avec succès !");
            System.out.println("📄 Fichier disponible: " + outputPath);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la génération: " + e.getMessage());
            e.printStackTrace();
        }
    }
}