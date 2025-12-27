package com.baticonnect.utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PDFGenerator {

    // ============================================================
    // 1. GÉNÉRATION RAPPORT PROJET (Avec liste de matériaux)
    // ============================================================
    public static void generateProjetPDF(String fileName, String projetTitre,
                                         String clientNom, LocalDate dateDebut,
                                         List<String> materials) throws IOException {

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            // Polices (Fonts)
            PDType1Font titleFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDType1Font normalFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
            PDType1Font boldFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);

            float yPosition = 750;
            float margin = 50;
            float lineHeight = 20;

            // --- Titre ---
            contentStream.beginText();
            contentStream.setFont(titleFont, 18);
            contentStream.newLineAtOffset(margin, yPosition);
            contentStream.showText("RAPPORT DE PROJET : " + projetTitre.toUpperCase());
            contentStream.endText();
            yPosition -= 40;

            // --- Informations Générales ---
            contentStream.beginText();
            contentStream.setFont(boldFont, 12);
            contentStream.newLineAtOffset(margin, yPosition);
            contentStream.showText("Client : ");
            contentStream.setFont(normalFont, 12);
            contentStream.showText(clientNom);
            contentStream.endText();
            yPosition -= lineHeight;

            contentStream.beginText();
            contentStream.setFont(boldFont, 12);
            contentStream.newLineAtOffset(margin, yPosition);
            contentStream.showText("Date de début : ");
            contentStream.setFont(normalFont, 12);
            contentStream.showText(dateDebut.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            contentStream.endText();
            yPosition -= 40;

            // --- Liste des Matériaux ---
            if (materials != null && !materials.isEmpty()) {
                contentStream.beginText();
                contentStream.setFont(boldFont, 14);
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText("📦 Matériaux Nécessaires :");
                contentStream.endText();
                yPosition -= 25;

                // En-tête Tableau
                contentStream.setLineWidth(1f);
                contentStream.moveTo(margin, yPosition + 5);
                contentStream.lineTo(550, yPosition + 5);
                contentStream.stroke();

                for (String material : materials) {
                    // Vérification saut de page
                    if (yPosition < 50) {
                        contentStream.close(); // Fermer l'ancienne page
                        page = new PDPage();
                        document.addPage(page);
                        contentStream = new PDPageContentStream(document, page); // Ouvrir nouvelle
                        yPosition = 750;

                        // Réinitialiser la font sur la nouvelle page
                        contentStream.setFont(normalFont, 12);
                    }

                    contentStream.beginText();
                    contentStream.setFont(normalFont, 12);
                    contentStream.newLineAtOffset(margin + 10, yPosition);
                    contentStream.showText("• " + material);
                    contentStream.endText();
                    yPosition -= lineHeight;
                }
            }

            contentStream.close(); // Toujours fermer le stream avant de sauvegarder
            document.save(fileName);
            System.out.println("✅ PDF Projet généré : " + fileName);
        }
    }

    // ============================================================
    // 2. GÉNÉRATION RAPPORT CHANTIER (Avancement)
    // ============================================================
    public static void generateRapportChantier(String fileName, String projetNom,
                                               String chefChantier, LocalDate date,
                                               String statut, double avancement) throws IOException {

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            PDType1Font titleFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDType1Font normalFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            float yPosition = 750;
            float margin = 50;

            // Titre
            contentStream.beginText();
            contentStream.setFont(titleFont, 20);
            contentStream.newLineAtOffset(margin, yPosition);
            contentStream.showText("RAPPORT D'AVANCEMENT");
            contentStream.endText();
            yPosition -= 50;

            // Détails
            String[] lines = {
                    "Projet : " + projetNom,
                    "Chef de Chantier : " + chefChantier,
                    "Date du rapport : " + date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    "------------------------------------------------",
                    "Statut actuel : " + statut,
                    "Avancement global : " + avancement + " %"
            };

            for (String line : lines) {
                contentStream.beginText();
                contentStream.setFont(normalFont, 14);
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText(line);
                contentStream.endText();
                yPosition -= 30;
            }

            contentStream.close();
            document.save(fileName);
            System.out.println("✅ Rapport Chantier généré : " + fileName);
        }
    }

    // ============================================================
    // 3. FEUILLE DE PRÉSENCE
    // ============================================================
    public static void generateFeuillePresence(String fileName, String ouvrierNom,
                                               String cin, String projet, String mois) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            PDType1Font boldFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDType1Font normalFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            float y = 750;
            float margin = 50;

            // En-tête
            contentStream.beginText();
            contentStream.setFont(boldFont, 16);
            contentStream.newLineAtOffset(margin, y);
            contentStream.showText("FEUILLE DE PRÉSENCE - " + mois.toUpperCase());
            contentStream.endText();
            y -= 40;

            // Info Ouvrier
            contentStream.beginText();
            contentStream.setFont(normalFont, 12);
            contentStream.newLineAtOffset(margin, y);
            contentStream.showText("Ouvrier : " + ouvrierNom + " (" + cin + ")");
            contentStream.endText();
            y -= 20;

            contentStream.beginText();
            contentStream.newLineAtOffset(margin, y);
            contentStream.showText("Chantier : " + projet);
            contentStream.endText();
            y -= 40;

            // Tableau simple
            contentStream.setFont(boldFont, 12);
            contentStream.beginText();
            contentStream.newLineAtOffset(margin, y);
            contentStream.showText("Jour       |   Matin   |   Soir   |   Signature");
            contentStream.endText();
            y -= 10;

            contentStream.moveTo(margin, y);
            contentStream.lineTo(500, y);
            contentStream.stroke();
            y -= 20;

            contentStream.setFont(normalFont, 12);
            for (int i = 1; i <= 15; i++) { // Exemple 15 jours
                if (y < 50) { // Nouvelle page si nécessaire
                    contentStream.close();
                    page = new PDPage();
                    document.addPage(page);
                    contentStream = new PDPageContentStream(document, page);
                    y = 750;
                    contentStream.setFont(normalFont, 12);
                }

                contentStream.beginText();
                contentStream.newLineAtOffset(margin, y);
                contentStream.showText("Jour " + i + "     |    [  ]    |   [  ]   |   __________");
                contentStream.endText();
                y -= 25;
            }

            contentStream.close();
            document.save(fileName);
            System.out.println("✅ Feuille Présence générée : " + fileName);
        }
    }

    // ============================================================
    // 4. FICHE DE PAIEMENT
    // ============================================================
    public static void generateFichePaiement(String fileName, String ouvrierNom,
                                             String cin, double salaireJournalier,
                                             int joursTravailles, String mois) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            PDType1Font titleFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDType1Font normalFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            float y = 700;
            float margin = 50;

            // Calculs
            double totalBrut = salaireJournalier * joursTravailles;
            double retenue = totalBrut * 0.05; // Exemple 5% retenue
            double netPayer = totalBrut - retenue;

            // Titre Encadré
            contentStream.setLineWidth(2f);
            contentStream.addRect(margin - 10, y - 15, 520, 40);
            contentStream.stroke();

            contentStream.beginText();
            contentStream.setFont(titleFont, 18);
            contentStream.newLineAtOffset(margin + 150, y);
            contentStream.showText("BULLETIN DE PAIE");
            contentStream.endText();
            y -= 60;

            // Contenu
            String[] lines = {
                    "Mois : " + mois,
                    "Ouvrier : " + ouvrierNom + " (CIN: " + cin + ")",
                    "--------------------------------------------------",
                    "Salaire Journalier : " + salaireJournalier + " DH",
                    "Jours Travaillés : " + joursTravailles + " jours",
                    "Salaire Brut : " + String.format("%.2f", totalBrut) + " DH",
                    "Retenues (Assurance/Avance) : -" + String.format("%.2f", retenue) + " DH",
                    "--------------------------------------------------",
            };

            for (String line : lines) {
                contentStream.beginText();
                contentStream.setFont(normalFont, 14);
                contentStream.newLineAtOffset(margin, y);
                contentStream.showText(line);
                contentStream.endText();
                y -= 30;
            }

            // Net à Payer (Gros et Gras)
            y -= 20;
            contentStream.beginText();
            contentStream.setFont(titleFont, 20);
            contentStream.newLineAtOffset(margin, y);
            contentStream.showText("NET À PAYER : " + String.format("%.2f", netPayer) + " DH");
            contentStream.endText();

            // Signature
            y -= 100;
            contentStream.beginText();
            contentStream.setFont(normalFont, 12);
            contentStream.newLineAtOffset(350, y);
            contentStream.showText("Signature du Gérant :");
            contentStream.endText();

            contentStream.close();
            document.save(fileName);
            System.out.println("✅ Fiche de Paie générée : " + fileName);
        }
    }
}