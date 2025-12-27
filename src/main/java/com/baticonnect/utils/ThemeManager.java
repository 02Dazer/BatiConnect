package com.baticonnect.utils;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Window;
import java.util.ArrayList;
import java.util.List;

public class ThemeManager {
    private static ThemeManager instance;

    // Propriété pour le thème actuel
    private ObjectProperty<String> currentTheme;

    // Liste des écouteurs pour les changements de thème
    private List<ThemeChangeListener> listeners;

    // Constantes pour les thèmes
    public static final String THEME_LIGHT = "clair";
    public static final String THEME_DARK = "sombre";
    public static final String THEME_AUTO = "auto";

    // Interface pour les écouteurs de changement de thème
    public interface ThemeChangeListener {
        void onThemeChanged(String newTheme);
    }

    private ThemeManager() {
        listeners = new ArrayList<>();
        currentTheme = new SimpleObjectProperty<>(THEME_LIGHT); // Thème clair par défaut
    }

    public static ThemeManager getInstance() {
        if (instance == null) {
            synchronized (ThemeManager.class) {
                if (instance == null) {
                    instance = new ThemeManager();
                }
            }
        }
        return instance;
    }

    // Getters et Setters
    public String getCurrentTheme() {
        return currentTheme.get();
    }

    public ObjectProperty<String> currentThemeProperty() {
        return currentTheme;
    }

    public void setTheme(String theme) {
        if (!theme.equals(currentTheme.get())) {
            System.out.println("Changement de thème de " + currentTheme.get() + " à " + theme);

            // Vérifier que le thème est valide
            if (!isValidTheme(theme)) {
                System.err.println("Thème invalide: " + theme + ". Utilisation du thème clair par défaut.");
                theme = THEME_LIGHT;
            }

            // Mettre à jour le thème
            currentTheme.set(theme);

            // Notifier tous les écouteurs
            notifyListeners(theme);

            // Appliquer le thème à toutes les fenêtres ouvertes
            applyThemeToAllWindows(theme);
        }
    }

    // Vérifie si un thème est valide
    private boolean isValidTheme(String theme) {
        return theme.equals(THEME_LIGHT) || theme.equals(THEME_DARK) || theme.equals(THEME_AUTO);
    }

    // Gestion des écouteurs
    public void addThemeChangeListener(ThemeChangeListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeThemeChangeListener(ThemeChangeListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners(String newTheme) {
        for (ThemeChangeListener listener : listeners) {
            try {
                listener.onThemeChanged(newTheme);
            } catch (Exception e) {
                System.err.println("Erreur lors de la notification d'un écouteur de thème: " + e.getMessage());
            }
        }
    }

    // Applique un thème à toutes les fenêtres ouvertes
    public void applyThemeToAllWindows(String theme) {
        try {
            javafx.application.Platform.runLater(() -> {
                for (Window window : Stage.getWindows()) {
                    if (window instanceof Stage) {
                        Scene scene = ((Stage) window).getScene();
                        if (scene != null) {
                            applyThemeToScene(scene, theme);
                        }
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Applique un thème à une scène spécifique
    public void applyThemeToScene(Scene scene, String theme) {
        if (scene == null) return;

        try {
            // Nettoyer les anciens styles
            scene.getStylesheets().clear();

            // Ajouter le style du thème
            String themeStylesheet = getThemeStylesheet(theme);
            if (themeStylesheet != null) {
                scene.getStylesheets().add(themeStylesheet);
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de l'application du thème à la scène: " + e.getMessage());
        }
    }

    // Retourne le chemin de la feuille de style CSS pour un thème donné
    public String getThemeStylesheet(String theme) {
        String resourcePath;
        switch (theme) {
            case THEME_DARK:
                resourcePath = "/styles/theme-sombre.css";
                break;
            case THEME_LIGHT:
            case THEME_AUTO:
            default:
                resourcePath = "/styles/theme-clair.css";
                break;
        }

        java.net.URL url = getClass().getResource(resourcePath);
        if (url == null) {
            System.err.println("ERREUR: Fichier CSS non trouvé: " + resourcePath);
            return null;
        }
        return url.toExternalForm();
    }
}