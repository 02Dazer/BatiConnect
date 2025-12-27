package com.baticonnect.models;
import java.time.LocalDate;

public class Ouvrier {
    private int id;
    private String nom, cin, specialite, niveau, telephone, projet, statut;
    private double salaire;
    private LocalDate dateEmbauche;

    public Ouvrier() {}

    // Constructeur Lecture
    public Ouvrier(int id, String nom, String cin, String specialite, String niveau, String telephone, double salaire, String projet, LocalDate dateEmbauche, String statut) {
        this.id = id; this.nom = nom; this.cin = cin; this.specialite = specialite; this.niveau = niveau;
        this.telephone = telephone; this.salaire = salaire; this.projet = projet; this.dateEmbauche = dateEmbauche; this.statut = statut;
    }

    // ✅ Constructeur Création (INDISPENSABLE)
    public Ouvrier(String nom, String cin, String specialite, String niveau, String telephone, double salaire, String projet, LocalDate dateEmbauche) {
        this.nom = nom; this.cin = cin; this.specialite = specialite; this.niveau = niveau;
        this.telephone = telephone; this.salaire = salaire; this.projet = projet; this.dateEmbauche = dateEmbauche;
        this.statut = "Actif";
    }

    // Getters standards...
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getCin() { return cin; }
    public String getSpecialite() { return specialite; }
    public String getNiveau() { return niveau; }
    public String getTelephone() { return telephone; }
    public double getSalaire() { return salaire; }
    public String getProjet() { return projet; }
    public LocalDate getDateEmbauche() { return dateEmbauche; }
    public String getStatut() { return statut; }
    public void setId(int id) { this.id = id; }
    @Override public String toString() { return nom; }
}