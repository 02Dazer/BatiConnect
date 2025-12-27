package com.baticonnect.services;

import com.baticonnect.dao.RapportDAO;
import com.baticonnect.models.Rapport; // THIS IMPORT WAS MISSING
import java.util.List;

public class RapportService {
    private RapportDAO rapportDAO = new RapportDAO();

    public boolean ajouterRapport(Rapport rapport) {
        return rapportDAO.ajouterRapport(rapport);
    }

    public List<Rapport> getAllRapports() {
        return rapportDAO.getAllRapports();
    }
}