package com.baticonnect.models;
import java.time.LocalDate;

public class Materiel {
    private int id;
    private String nom, type, unite, projet, fournisseur;
    private int quantite;
    private double prix;
    private LocalDate date;

    public Materiel(String nom, String type, int quantite, String unite, double prix, String projet, String fournisseur, LocalDate date) {
        this.nom = nom; this.type = type; this.quantite = quantite; this.unite = unite;
        this.prix = prix; this.projet = projet; this.fournisseur = fournisseur; this.date = date;
    }
    // Getters
    public String getNom() { return nom; }
    public String getType() { return type; }
    public int getQuantite() { return quantite; }
    public String getUnite() { return unite; }
    public double getPrix() { return prix; }
    public String getProjet() { return projet; }
    public String getFournisseur() { return fournisseur; }
    public LocalDate getDate() { return date; }
    public void setId(int id) { this.id = id; }
}