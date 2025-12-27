package com.baticonnect.controllers;

import com.baticonnect.dao.UtilisateurDAO;
import com.baticonnect.utils.LanguageManager;
import com.baticonnect.utils.ThemeManager;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

public class ParametresController {

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
    private LanguageManager languageManager;
    private FileChooser fileChooser;
    private String currentEmail;
    private String currentRole;

    private static final String DEFAULT_PROFILE_IMAGE = "/images/default-profile.png";
    private static final String USER_PROFILES_DIR = "user_profiles";

    // =========================================================================
    // ÉLÉMENTS FXML (Doivent correspondre exactement aux fx:id du fichier FXML)
    // =========================================================================

    // En-tête
    @FXML private Button btnRetour;
    @FXML private Label titleLabel, subtitleLabel, roleLabel;

    // Photo de Profil
    @FXML private Label profileSectionLabel, modifyPhotoLabel, formatsLabel, imageStatusLabel;
    @FXML private ImageView profileImageView;
    @FXML private ProgressIndicator imageLoadingIndicator;
    @FXML private Button btnChangerPhoto, btnSupprimerPhoto, btnPhotoDefaut;

    // Informations Personnelles
    @FXML private Label personalInfoLabel;
    @FXML private Label nomLabel, prenomLabel, emailLabel, telephoneLabel, roleLabelTitle, adresseLabel;
    @FXML private TextField nomField, prenomField, emailField, telephoneField, roleField, adresseField;
    @FXML private Button btnSauvegarderInfos;

    // Sécurité
    @FXML private Label securitySectionLabel, changePasswordLabel, passwordChangeInfoLabel;
    @FXML private Label currentPasswordLabel, newPasswordLabel;
    @FXML private PasswordField oldPasswordField, newPasswordField;
    @FXML private Button btnChangerPassword;
    @FXML private Label lastLoginTextLabel, lastLoginLabel;

    // Langue (Boutons au lieu de ComboBox)
    @FXML private Label languageSectionLabel, chooseLanguageLabel, languageSaveNoticeLabel;
    @FXML private Button btnFrench, btnEnglish, btnArabic;

    // Thème
    @FXML private Label themeSectionLabel, chooseThemeLabel, themeSaveNoticeLabel;
    @FXML private Label themeClairLabel, themeClairDescLabel;
    @FXML private Label themeSombreLabel, themeSombreDescLabel;
    @FXML private Label themeAutoLabel, themeAutoDescLabel;

    // Notifications
    @FXML private Label notificationSectionLabel;
    @FXML private CheckBox cbNotificationsEmail, cbNotificationsSMS, cbNotificationsProjets, cbNotificationsMessages;
    @FXML private Button btnSauvegarderNotifs;

    // Actions
    @FXML private Button btnExporterDonnees, btnSupprimerCompte;
    @FXML private Label copyrightLabel;

    // =========================================================================
    // INITIALISATION
    // =========================================================================

    @FXML
    public void initialize() {
        try {
            languageManager = LanguageManager.getInstance();
            fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));

            // Charger les données
            loadUserData();
            updateAllTexts();

            // Configurer les actions des boutons (car pas de onAction="#..." dans le FXML pour certains)
            setupEventHandlers();

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur init Parametres: " + e.getMessage());
        }
    }

    private void setupEventHandlers() {
        // Navigation & Actions principales
        if (btnRetour != null) btnRetour.setOnAction(e -> handleRetour());
        if (btnSauvegarderInfos != null) btnSauvegarderInfos.setOnAction(e -> handleSauvegarderInfos());
        if (btnSauvegarderNotifs != null) btnSauvegarderNotifs.setOnAction(e -> handleSauvegarderNotifs());

        // Photo
        if (btnChangerPhoto != null) btnChangerPhoto.setOnAction(e -> handleChangerPhoto());
        if (btnSupprimerPhoto != null) btnSupprimerPhoto.setOnAction(e -> handleSupprimerPhoto());
        if (btnPhotoDefaut != null) btnPhotoDefaut.setOnAction(e -> handlePhotoDefaut());

        // Langues
        if (btnFrench != null) btnFrench.setOnAction(e -> changeLanguage(Locale.FRENCH));
        if (btnEnglish != null) btnEnglish.setOnAction(e -> changeLanguage(Locale.ENGLISH));
        if (btnArabic != null) btnArabic.setOnAction(e -> changeLanguage(new Locale("ar")));

        // Sécurité
        if (btnChangerPassword != null) btnChangerPassword.setOnAction(e -> handleChangerPassword());

        // Actions Compte
        if (btnSupprimerCompte != null) btnSupprimerCompte.setOnAction(e -> handleSupprimerCompte());
        if (btnExporterDonnees != null) btnExporterDonnees.setOnAction(e -> showAlert("Info", "Exportation non disponible en démo."));
    }

    private void loadUserData() {
        currentEmail = LoginController.getCurrentUserEmail();
        currentRole = LoginController.getCurrentUserRole();

        if (currentEmail == null) return;
        if (roleLabel != null) roleLabel.setText(currentRole);

        Map<String, String> userData = utilisateurDAO.getUserByEmail(currentEmail);
        if (userData != null) {
            if (nomField != null) nomField.setText(userData.get("nom"));
            if (prenomField != null) prenomField.setText(userData.get("prenom"));
            if (emailField != null) emailField.setText(userData.get("email"));
            if (telephoneField != null) telephoneField.setText(userData.get("telephone"));
            if (roleField != null) roleField.setText(userData.get("role"));
            if (adresseField != null) adresseField.setText(userData.get("adresse"));

            String photo = userData.getOrDefault("photo_profil", DEFAULT_PROFILE_IMAGE);
            loadProfileImage(photo);

            if (lastLoginLabel != null) {
                lastLoginLabel.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            }
        }
    }

    // =========================================================================
    // LOGIQUE MÉTIER
    // =========================================================================

    private void changeLanguage(Locale locale) {
        languageManager.setLocale(locale);
        utilisateurDAO.updateUserPreferences(currentEmail, locale.getLanguage(), "clair");
        updateAllTexts();
    }

    private void updateAllTexts() {
        // Cette méthode met à jour les labels selon la langue choisie
        // Assurez-vous d'avoir les clés dans vos fichiers .properties ou utilisez les valeurs par défaut ici

        if (titleLabel != null) titleLabel.setText(languageManager.getString("settings.title", "Paramètres du Compte"));
        if (subtitleLabel != null) subtitleLabel.setText(languageManager.getString("settings.subtitle", "Gérez vos informations et préférences"));
        if (btnRetour != null) btnRetour.setText(languageManager.getString("button.back", "← Retour"));

        // Sections
        if (profileSectionLabel != null) profileSectionLabel.setText(languageManager.getString("section.profile", "Photo de Profil"));
        if (personalInfoLabel != null) personalInfoLabel.setText(languageManager.getString("section.info", "Informations Personnelles"));
        if (securitySectionLabel != null) securitySectionLabel.setText(languageManager.getString("section.security", "Sécurité"));
        if (languageSectionLabel != null) languageSectionLabel.setText(languageManager.getString("section.language", "Langue"));
        if (themeSectionLabel != null) themeSectionLabel.setText(languageManager.getString("section.theme", "Apparence"));

        // Labels champs
        if (nomLabel != null) nomLabel.setText("Nom");
        if (prenomLabel != null) prenomLabel.setText("Prénom");
        if (emailLabel != null) emailLabel.setText("Email");
        if (telephoneLabel != null) telephoneLabel.setText("Téléphone");
        if (adresseLabel != null) adresseLabel.setText("Adresse");
        if (roleLabelTitle != null) roleLabelTitle.setText("Rôle");

        // Boutons
        if (btnSauvegarderInfos != null) btnSauvegarderInfos.setText("Sauvegarder les modifications");
        if (btnChangerPhoto != null) btnChangerPhoto.setText("Changer");
        if (btnSupprimerPhoto != null) btnSupprimerPhoto.setText("Supprimer");
        if (btnPhotoDefaut != null) btnPhotoDefaut.setText("Par défaut");
    }

    private void loadProfileImage(String path) {
        try {
            if (path == null || path.isEmpty()) path = DEFAULT_PROFILE_IMAGE;
            File file = new File(path);
            Image image;
            if (file.exists()) {
                image = new Image(file.toURI().toString());
            } else {
                image = new Image(getClass().getResourceAsStream(DEFAULT_PROFILE_IMAGE));
            }
            if (profileImageView != null) profileImageView.setImage(image);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================================
    // HANDLERS (ACTIONS)
    // =========================================================================

    private void handleSauvegarderInfos() {
        if (nomField.getText().isEmpty() || prenomField.getText().isEmpty()) {
            showAlert("Erreur", "Le nom et le prénom sont obligatoires.");
            return;
        }
        boolean success = utilisateurDAO.updateInfoPersonnelles(
                currentEmail, nomField.getText(), prenomField.getText(),
                telephoneField.getText(), adresseField.getText()
        );
        if (success) showAlert("Succès", "Informations mises à jour !");
        else showAlert("Erreur", "Erreur base de données.");
    }

    private void handleChangerPhoto() {
        File file = fileChooser.showOpenDialog(btnRetour.getScene().getWindow());
        if (file != null) {
            try {
                if (imageLoadingIndicator != null) imageLoadingIndicator.setVisible(true);

                File dir = new File(USER_PROFILES_DIR);
                if (!dir.exists()) dir.mkdirs();

                String newFileName = "profile_" + System.currentTimeMillis() + ".jpg";
                File destFile = new File(dir, newFileName);
                Files.copy(file.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

                loadProfileImage(destFile.getAbsolutePath());
                utilisateurDAO.updatePhotoProfil(currentEmail, destFile.getAbsolutePath());

                if (imageStatusLabel != null) imageStatusLabel.setText("Photo mise à jour");

            } catch (IOException e) {
                showAlert("Erreur", "Impossible de sauvegarder l'image.");
            } finally {
                if (imageLoadingIndicator != null) imageLoadingIndicator.setVisible(false);
            }
        }
    }

    private void handleChangerPassword() {
        // Logique simplifiée pour la démo
        String oldP = oldPasswordField.getText();
        String newP = newPasswordField.getText();
        if(oldP.isEmpty() || newP.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir les champs mot de passe.");
            return;
        }
        showAlert("Info", "Fonctionnalité de changement de mot de passe à implémenter dans le DAO.");
        // Pour implémenter : utilisateurDAO.updatePassword(currentEmail, newP);
    }

    private void handleSauvegarderNotifs() {
        showAlert("Succès", "Préférences de notifications enregistrées.");
    }

    private void handlePhotoDefaut() {
        utilisateurDAO.updatePhotoProfil(currentEmail, DEFAULT_PROFILE_IMAGE);
        loadProfileImage(DEFAULT_PROFILE_IMAGE);
    }

    private void handleSupprimerPhoto() {
        handlePhotoDefaut();
    }

    private void handleSupprimerCompte() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Danger");
        alert.setHeaderText("Suppression du compte");
        alert.setContentText("Êtes-vous sûr ? Cette action est irréversible.");
        alert.showAndWait();
    }

    private void handleRetour() {
        try {
            String fxmlPath = "/view/login.fxml";
            if ("Gérant".equals(currentRole)) fxmlPath = "/view/gerant.fxml";
            else if ("Chef de Chantier".equals(currentRole)) fxmlPath = "/view/chefChantier.fxml";
            else if ("Client".equals(currentRole)) fxmlPath = "/view/client.fxml";

            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) btnRetour.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Handlers pour les thèmes (liés via onMouseClicked dans FXML)
    @FXML private void handleThemeClair() { ThemeManager.getInstance().setTheme("clair"); }
    @FXML private void handleThemeSombre() { ThemeManager.getInstance().setTheme("sombre"); }
    @FXML private void handleThemeAuto() { ThemeManager.getInstance().setTheme("clair"); } // Défaut

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}