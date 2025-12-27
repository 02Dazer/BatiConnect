package com.baticonnect.controllers;

import com.baticonnect.dao.MessageDAO;
import com.baticonnect.dao.ProjetDAO;
import com.baticonnect.models.Projet;
import com.baticonnect.utils.ThemeManager;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class GerantController {

    @FXML private Button btnTableauBord, btnProjets, btnRapports, btnMessages, btnParametres, btnDeconnexion;
    @FXML private VBox tableauBordContent, projetsContent, rapportsContent, messagesContent, detailsProjetContent, vboxParametres;
    @FXML private Label kpiBudgetTotal, lblTotalMessages;

    @FXML private VBox formAjoutProjet;
    @FXML private TextField txtNomProjet, txtClientProjet, txtAdresseProjet, txtBudgetProjet;
    @FXML private ComboBox<String> comboChefProjet;
    @FXML private DatePicker dateDebutProjet, dateFinProjet;

    private ProjetDAO projetDAO = new ProjetDAO();
    private MessageDAO messageDAO = new MessageDAO();

    @FXML
    public void initialize() {
        if(btnDeconnexion != null) {
            Platform.runLater(() -> {
                try {
                    Scene scene = btnDeconnexion.getScene();
                    if(scene != null) {
                        ThemeManager.getInstance().applyThemeToScene(scene, ThemeManager.getInstance().getCurrentTheme());
                    }
                } catch (Exception e) {
                    System.out.println("ThemeManager non dispo");
                }
            });
        }

        chargerKPIs();
        chargerMessages();
        if(comboChefProjet != null) comboChefProjet.getItems().addAll("Youssef Alami", "Fatima Bennani", "Karim Idrissi");
    }

    @FXML private void handleTableauBord() { switchView(tableauBordContent); }
    @FXML private void handleProjets() { switchView(projetsContent); }
    @FXML private void handleRapports() { switchView(rapportsContent); }
    @FXML private void handleMessages() { switchView(messagesContent); chargerMessages(); }
    @FXML private void handleParametres() { switchView(vboxParametres); }

    @FXML private void handleRetourProjets() {
        if(detailsProjetContent != null) detailsProjetContent.setVisible(false);
        switchView(projetsContent);
    }

    private void switchView(VBox viewToShow) {
        if(tableauBordContent != null) tableauBordContent.setVisible(false);
        if(projetsContent != null) projetsContent.setVisible(false);
        if(rapportsContent != null) rapportsContent.setVisible(false);
        if(messagesContent != null) messagesContent.setVisible(false);
        if(detailsProjetContent != null) detailsProjetContent.setVisible(false);
        if(vboxParametres != null) vboxParametres.setVisible(false);
        if(viewToShow != null) viewToShow.setVisible(true);
    }

    private void chargerKPIs() {
        List<Projet> projets = projetDAO.getAllProjets();
        double totalBudget = projets.stream().mapToDouble(Projet::getBudget).sum();
        if (kpiBudgetTotal != null) kpiBudgetTotal.setText(String.format("%,.1fM DH", totalBudget / 1000000));
    }

    @FXML private void handleAjouterProjet() { if(formAjoutProjet != null) formAjoutProjet.setVisible(true); }
    @FXML private void handleAnnulerProjet() { if(formAjoutProjet != null) formAjoutProjet.setVisible(false); }

    @FXML private void handleEnregistrerProjet() {
        try {
            double budget = Double.parseDouble(txtBudgetProjet.getText().replace(",", "."));
            Projet p = new Projet(txtNomProjet.getText(), txtClientProjet.getText(), txtAdresseProjet.getText(), budget, "En cours", comboChefProjet.getValue(), dateDebutProjet.getValue(), dateFinProjet.getValue());
            projetDAO.ajouterProjet(p, 0, 0);
            showAlert("Succès", "Projet ajouté !");
            handleAnnulerProjet();
            chargerKPIs();
        } catch (Exception e) { showAlert("Erreur", "Vérifiez les champs."); }
    }

    private void chargerMessages() {
        if (messagesContent == null) return;
        if(lblTotalMessages != null) lblTotalMessages.setText("0");
    }

    @FXML private void handleDeconnexion() {
        try {
            LoginController.clearCurrentUser();
            Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));
            Stage stage = (Stage) btnDeconnexion.getScene().getWindow();
            stage.setScene(new Scene(root, 1000, 700));
        } catch (IOException e) { e.printStackTrace(); }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}