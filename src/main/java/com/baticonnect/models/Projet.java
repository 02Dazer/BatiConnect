package com.baticonnect.models;
import java.time.LocalDate;

public class Projet {
    private int id;
    private String nom, client, adresse, statut, chef;
    private double budget;
    private LocalDate dateDebut, dateFin;
    private int progression; // ✅ Nouveau
    private String imagePath; // ✅ Nouveau

    public Projet(String nom, String client, String adresse, double budget, String statut, String chef, LocalDate dateDebut, LocalDate dateFin) {
        this.nom = nom; this.client = client; this.adresse = adresse; this.budget = budget;
        this.statut = statut; this.chef = chef; this.dateDebut = dateDebut; this.dateFin = dateFin;
        this.progression = 0;
        this.imagePath = "/images/default-project.jpg";
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public String getClient() { return client; }
    public String getAdresse() { return adresse; }
    public double getBudget() { return budget; }
    public String getStatut() { return statut; }
    public String getChef() { return chef; }
    public LocalDate getDateDebut() { return dateDebut; }
    public LocalDate getDateFin() { return dateFin; }

    // ✅ Les méthodes qui manquaient
    public int getProgression() { return progression; }
    public void setProgression(int progression) { this.progression = progression; }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}