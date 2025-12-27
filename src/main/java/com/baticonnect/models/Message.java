package com.baticonnect.models;
import java.time.LocalDateTime;

public class Message {
    private String expediteur, destinataire, contenu, projetConcerne;
    private boolean lu;
    private LocalDateTime dateEnvoi;

    public Message(String expediteur, String destinataire, String contenu, String projetConcerne) {
        this.expediteur = expediteur; this.destinataire = destinataire;
        this.contenu = contenu; this.projetConcerne = projetConcerne;
        this.dateEnvoi = LocalDateTime.now();
    }
    // Getters
    public String getExpediteur() { return expediteur; }
    public String getContenu() { return contenu; }
    public String getProjetConcerne() { return projetConcerne; }
    public boolean isLu() { return lu; }
    public void setLu(boolean lu) { this.lu = lu; }
    public LocalDateTime getDateEnvoi() { return dateEnvoi; }
    public void setDateEnvoi(LocalDateTime d) { this.dateEnvoi = d; }
}