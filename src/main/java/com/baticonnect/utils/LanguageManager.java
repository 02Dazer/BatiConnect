package com.baticonnect.utils;

import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageManager {
    private static LanguageManager instance;
    private Locale currentLocale;
    private ResourceBundle bundle;

    private LanguageManager() {
        currentLocale = Locale.FRENCH; // Langue par défaut
        loadBundle();
    }

    public static LanguageManager getInstance() {
        if (instance == null) {
            instance = new LanguageManager();
        }
        return instance;
    }

    public void setLocale(Locale locale) {
        this.currentLocale = locale;
        loadBundle();
    }

    public Locale getCurrentLocale() {
        return currentLocale;
    }

    private void loadBundle() {
        try {
            // Assurez-vous d'avoir des fichiers messages_fr.properties, etc.
            // Sinon, cela évitera au moins le crash de l'application
            bundle = ResourceBundle.getBundle("i18n.messages", currentLocale);
        } catch (Exception e) {
            System.out.println("Fichier de langue introuvable, utilisation des valeurs par défaut.");
            bundle = null;
        }
    }

    public String getString(String key) {
        if (bundle != null && bundle.containsKey(key)) {
            return bundle.getString(key);
        }
        return key; // Retourne la clé si la traduction manque (pour éviter le crash)
    }

    // Méthode helper pour éviter les erreurs si on passe 2 arguments
    public String getString(String key, String defaultValue) {
        if (bundle != null && bundle.containsKey(key)) {
            return bundle.getString(key);
        }
        return defaultValue;
    }
}