package com.baticonnect.controllers;

import com.baticonnect.dao.UtilisateurDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Map;

public class LoginController {

    // === GESTION DE SESSION (Variables statiques) ===
    public static String currentUserEmail;
    public static String currentUserRole;

    public static String getCurrentUserEmail() {
        return currentUserEmail;
    }

    public static String getCurrentUserRole() {
        return currentUserRole;
    }

    public static void clearCurrentUser() {
        currentUserEmail = null;
        currentUserRole = null;
    }
    // ================================================

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Button loginButton;
    @FXML private Button signupButton;
    @FXML private Label errorLabel;

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    @FXML
    public void initialize() {
        if (roleComboBox.getItems().isEmpty()) {
            roleComboBox.getItems().addAll("Gérant", "Chef de Chantier", "Client");
        }
    }

    @FXML
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String selectedRole = roleComboBox.getValue();

        if (email.isEmpty() || password.isEmpty() || selectedRole == null) {
            errorLabel.setText("Veuillez remplir tous les champs.");
            return;
        }

        Map<String, String> user = utilisateurDAO.authenticateUser(email, password, selectedRole);

        if (user != null) {
            // Sauvegarde de la session
            currentUserEmail = user.get("email");
            currentUserRole = selectedRole;

            System.out.println("Connexion réussie : " + user.get("nom"));
            redirigerVersDashboard(selectedRole);
        } else {
            errorLabel.setText("Identifiants incorrects.");
        }
    }

    private void redirigerVersDashboard(String role) {
        try {
            String fxmlPath = "";
            String title = "";

            switch (role) {
                case "Gérant":
                    fxmlPath = "/view/gerant.fxml";
                    title = "Espace Gérant";
                    break;
                case "Chef de Chantier":
                    fxmlPath = "/view/chefChantier.fxml";
                    title = "Espace Chef de Chantier";
                    break;
                case "Client":
                    fxmlPath = "/view/client.fxml";
                    title = "Espace Client";
                    break;
                default:
                    errorLabel.setText("Erreur de rôle.");
                    return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Erreur de chargement de la vue.");
        }
    }

    @FXML
    private void handleGoToSignup() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/signup.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) signupButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}