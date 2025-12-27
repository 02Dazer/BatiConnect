package com.baticonnect.services;

import com.baticonnect.dao.OuvrierDAO;
import com.baticonnect.models.Ouvrier;
import java.util.List;

public class OuvrierService {

    private OuvrierDAO ouvrierDAO = new OuvrierDAO();

    public List<Ouvrier> getAllOuvriers() {
        return ouvrierDAO.getAllOuvriers();
    }

    public boolean ajouterOuvrier(Ouvrier ouvrier) {
        // Validation simple : le salaire doit être positif
        if (ouvrier.getSalaire() <= 0) {
            return false;
        }
        return ouvrierDAO.ajouterOuvrier(ouvrier);
    }

    public boolean supprimerOuvrier(int id) {
        return ouvrierDAO.supprimerOuvrier(id);
    }
}