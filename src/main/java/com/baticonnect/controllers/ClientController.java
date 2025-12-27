package com.baticonnect.controllers;

import com.baticonnect.dao.MessageDAO;
import com.baticonnect.dao.ProjetDAO;
import com.baticonnect.dao.UtilisateurDAO;
import com.baticonnect.models.Projet;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ClientController {

    @FXML private Label lblUsername;
    @FXML private ComboBox<String> cmbProject;
    @FXML private TextArea txtMessage;
    @FXML private Button btnSendMessage, btnDeconnexion;

    @FXML private Label lblNomProjet, lblStatutProjet, lblPourcentage;
    @FXML private ProgressBar progressProjet;

    private MessageDAO messageDAO = new MessageDAO();
    private ProjetDAO projetDAO = new ProjetDAO();
    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    private final String EMAIL_GERANT = "youssef.admin.bati@gmail.com";

    @FXML
    public void initialize() {
        String email = LoginController.getCurrentUserEmail();

        if (email != null && !email.isEmpty()) {
            Map<String, String> user = utilisateurDAO.getUserByEmail(email);
            if (user != null && lblUsername != null) {
                lblUsername.setText("Espace Client : " + user.get("nom") + " " + user.get("prenom"));
            }
        } else {
            if (lblUsername != null) lblUsername.setText("Espace Client : Invité");
        }

        loadProjets();
    }

    private void loadProjets() {
        if (cmbProject == null) return;

        cmbProject.getItems().clear();
        List<Projet> projets = projetDAO.getAllProjets();

        if (!projets.isEmpty()) {
            Projet monProjet = projets.get(0);

            if(lblNomProjet != null) lblNomProjet.setText(monProjet.getNom());
            if(lblStatutProjet != null) lblStatutProjet.setText(monProjet.getStatut());

            double progress = "Terminé".equals(monProjet.getStatut()) ? 1.0 : 0.45;
            if(progressProjet != null) progressProjet.setProgress(progress);
            if(lblPourcentage != null) lblPourcentage.setText((int)(progress * 100) + "%");

            for (Projet p : projets) {
                cmbProject.getItems().add(p.getNom());
            }
            cmbProject.getSelectionModel().selectFirst();
        } else {
            if(lblNomProjet != null) lblNomProjet.setText("Aucun projet");
        }
    }

    @FXML
    private void handleSendMessage() {
        String contenu = txtMessage.getText();
        String projet = cmbProject.getValue();

        if (contenu == null || contenu.trim().isEmpty() || projet == null) {
            showAlert("Erreur", "Veuillez remplir le message et choisir un projet.");
            return;
        }

        String senderEmail = LoginController.getCurrentUserEmail();
        if(senderEmail == null) senderEmail = "client@test.com";

        if (messageDAO.envoyerMessage(senderEmail, EMAIL_GERANT, contenu, projet)) {
            showAlert("Succès", "Message envoyé au gérant !");
            txtMessage.clear();
        } else {
            showAlert("Erreur", "Échec de l'envoi.");
        }
    }

    @FXML
    private void handleDeconnexion() {
        try {
            LoginController.clearCurrentUser();
            Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));
            Stage stage = (Stage) btnDeconnexion.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) { e.printStackTrace(); }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}