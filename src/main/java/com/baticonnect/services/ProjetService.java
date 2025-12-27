package com.baticonnect.services;

import com.baticonnect.dao.ProjetDAO;
import com.baticonnect.models.Projet;
import java.util.List;

public class ProjetService {
    private ProjetDAO projetDAO = new ProjetDAO();

    public List<Projet> getAllProjets() {
        return projetDAO.getAllProjets();
    }

    public boolean ajouterProjet(Projet projet, int clientId, int chefId) {
        if (projet.getBudget() < 0) return false;
        return projetDAO.ajouterProjet(projet, clientId, chefId);
    }
}