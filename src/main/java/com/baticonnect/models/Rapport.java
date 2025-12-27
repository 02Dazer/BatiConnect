package com.baticonnect.models;
import java.time.LocalDate;

public class Rapport {
    private int id;
    private String titre; // Titre et non Nom
    private String projet, type, statut, contenu;
    private LocalDate date;

    public Rapport(String titre, String projet, String type) {
        this.titre = titre;
        this.projet = projet;
        this.type = type;
        this.date = LocalDate.now();
        this.statut = "Brouillon";
        this.contenu = "";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    // Le getter utilisé par ton contrôleur :
    public String getTitre() { return titre; }

    public String getProjet() { return projet; }
    public String getType() { return type; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}