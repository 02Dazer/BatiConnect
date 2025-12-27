package com.baticonnect.controllers;

import com.baticonnect.dao.UtilisateurDAO;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;
import java.util.regex.Pattern;

public class SignupController {

    @FXML private TextField nomField, prenomField, emailField, telephoneField, adresseField;
    @FXML private PasswordField passwordField, confirmPasswordField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Button inscrireButton, retourButton;
    @FXML private Label messageLabel, errorLabel;

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    @FXML
    public void initialize() {
        if (roleComboBox.getItems().isEmpty()) {
            roleComboBox.getItems().addAll("Gérant", "Chef de Chantier", "Client");
        }
    }

    @FXML
    private void handleSignup() {
        errorLabel.setText("");
        messageLabel.setText("");

        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String email = emailField.getText().trim();
        String tel = telephoneField.getText().trim();
        String pass = passwordField.getText();
        String confirm = confirmPasswordField.getText();
        String role = roleComboBox.getValue();
        String adresse = adresseField.getText().trim();

        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || pass.isEmpty() || role == null) {
            errorLabel.setText("Veuillez remplir les champs obligatoires.");
            return;
        }

        if (!pass.equals(confirm)) {
            errorLabel.setText("Les mots de passe ne correspondent pas.");
            return;
        }

        if (utilisateurDAO.emailExiste(email)) {
            errorLabel.setText("Cet email est déjà utilisé.");
            return;
        }

        boolean success = utilisateurDAO.ajouterUtilisateur(nom, prenom, email, tel, pass, role, adresse);

        if (success) {
            messageLabel.setText("Compte créé avec succès ! Redirection...");
            inscrireButton.setDisable(true);

            PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
            pause.setOnFinished(e -> handleRetour());
            pause.play();
        } else {
            errorLabel.setText("Erreur lors de l'enregistrement.");
        }
    }

    @FXML
    private void handleRetour() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("BatiConnect - Connexion");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}