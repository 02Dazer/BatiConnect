package com.baticonnect.services;

import com.baticonnect.utils.PDFGenerator;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class DocumentService {
    // This overload is needed for ReportGenerator.java
    public static void generateProjectReport(String outputPath) throws IOException {
        String titre = "Rapport Projet";
        String client = "Client Defaut";
        LocalDate date = LocalDate.now();
        List<String> materiaux = Collections.emptyList();

        PDFGenerator.generateProjetPDF(outputPath, titre, client, date, materiaux);
    }

    // This overload is for detailed reports
    public static void generateProjectReport(String outputPath, String titre, String client, LocalDate date, List<String> materiaux) throws IOException {
        PDFGenerator.generateProjetPDF(outputPath, titre, client, date, materiaux);
    }
}