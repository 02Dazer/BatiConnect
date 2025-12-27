package com.baticonnect.services;

import com.baticonnect.dao.UtilisateurDAO;
import java.util.Map;

public class UserService {

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    public Map<String, String> authenticate(String email, String password, String role) {
        return utilisateurDAO.authenticateUser(email, password, role);
    }

    public boolean register(String nom, String prenom, String email, String tel, String pass, String role, String adresse) {
        if (utilisateurDAO.emailExiste(email)) {
            return false;
        }
        return utilisateurDAO.ajouterUtilisateur(nom, prenom, email, tel, pass, role, adresse);
    }

    public Map<String, String> getUserInfo(String email) {
        return utilisateurDAO.getUserByEmail(email);
    }

    public boolean updateProfile(String email, String nom, String prenom, String tel, String adresse) {
        return utilisateurDAO.updateInfoPersonnelles(email, nom, prenom, tel, adresse);
    }
}