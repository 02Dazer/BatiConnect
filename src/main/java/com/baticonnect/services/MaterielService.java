package com.baticonnect.services;

import com.baticonnect.dao.MaterielDAO;
import com.baticonnect.models.Materiel;
import java.util.List;

public class MaterielService {

    private MaterielDAO materielDAO = new MaterielDAO();

    public List<Materiel> getAllMateriels() {
        return materielDAO.getAllMateriels();
    }

    public boolean ajouterMateriel(Materiel materiel) {
        // Validation : quantité et prix doivent être positifs
        if (materiel.getQuantite() <= 0 || materiel.getPrix() <= 0) {
            return false;
        }
        return materielDAO.ajouterMateriel(materiel);
    }

    public boolean supprimerMateriel(int id) {
        return materielDAO.supprimerMateriel(id);
    }
}