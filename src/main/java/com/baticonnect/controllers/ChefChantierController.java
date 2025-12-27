package com.baticonnect.controllers;

import com.baticonnect.dao.*;
import com.baticonnect.models.*;
import com.baticonnect.services.OuvrierService; // Import du service

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class ChefChantierController {

    @FXML private VBox paneDashboard, paneMateriel, paneOuvriers, paneRapports;
    @FXML private Label lblCountMateriel, lblCountOuvriers, lblCountRapports;

    // MATERIEL
    @FXML private TableView<Materiel> tableMateriel;
    @FXML private TableColumn<Materiel, String> colNomMateriel, colQuantiteMateriel, colProjetMateriel;
    @FXML private TextField txtNomMateriel, txtQuantiteMateriel;
    @FXML private ComboBox<String> cmbProjetMateriel;

    // OUVRIERS
    @FXML private TableView<Ouvrier> tableOuvriers;
    @FXML private TableColumn<Ouvrier, String> colNomOuvrier, colSpecialiteOuvrier, colProjetOuvrier;
    @FXML private TextField txtNomOuvrier, txtSpecialiteOuvrier;
    @FXML private ComboBox<String> cmbProjetOuvrier;

    // RAPPORTS
    @FXML private TableView<Rapport> tableRapports;
    @FXML private TableColumn<Rapport, String> colTitreRapport, colStatutRapport;
    @FXML private TextField txtTitreRapport;
    @FXML private ComboBox<String> cmbProjetRapport;

    @FXML private Button btnLogout;

    private MaterielDAO materielDAO = new MaterielDAO();
    // Utilisation du Service pour les ouvriers (validation salaire)
    private OuvrierService ouvrierService = new OuvrierService();
    private RapportDAO rapportDAO = new RapportDAO();
    private ProjetDAO projetDAO = new ProjetDAO();

    @FXML public void initialize() {
        setupTables();
        loadData();
        setupCombos();
        afficherDashboard();
    }

    private void updateStats() {
        if(tableMateriel != null) lblCountMateriel.setText(String.valueOf(tableMateriel.getItems().size()));
        if(tableOuvriers != null) lblCountOuvriers.setText(String.valueOf(tableOuvriers.getItems().size()));
        if(tableRapports != null) lblCountRapports.setText(String.valueOf(tableRapports.getItems().size()));
    }

    @FXML private void afficherDashboard() { switchView(paneDashboard); updateStats(); }
    @FXML private void afficherMateriel() { switchView(paneMateriel); }
    @FXML private void afficherOuvriers() { switchView(paneOuvriers); }
    @FXML private void afficherRapports() { switchView(paneRapports); }

    private void switchView(VBox view) {
        if(paneDashboard != null) paneDashboard.setVisible(false);
        if(paneMateriel != null) paneMateriel.setVisible(false);
        if(paneOuvriers != null) paneOuvriers.setVisible(false);
        if(paneRapports != null) paneRapports.setVisible(false);
        if(view != null) view.setVisible(true);
    }

    private void setupTables() {
        if (colNomMateriel != null) {
            colNomMateriel.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNom()));
            colQuantiteMateriel.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getQuantite())));
            colProjetMateriel.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProjet()));
        }
        if (colNomOuvrier != null) {
            colNomOuvrier.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNom()));
            colSpecialiteOuvrier.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSpecialite()));
            colProjetOuvrier.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProjet()));
        }
        if (colTitreRapport != null) {
            // ICI: getTitre() fonctionnera maintenant car on a mis à jour le modèle Rapport
            colTitreRapport.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitre()));
            colStatutRapport.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatut()));
        }
    }

    private void loadData() {
        if(tableMateriel != null) tableMateriel.setItems(FXCollections.observableArrayList(materielDAO.getAllMateriels()));
        if(tableOuvriers != null) tableOuvriers.setItems(FXCollections.observableArrayList(ouvrierService.getAllOuvriers()));
        if(tableRapports != null) tableRapports.setItems(FXCollections.observableArrayList(rapportDAO.getAllRapports()));
    }

    private void setupCombos() {
        List<String> projets = projetDAO.getAllProjets().stream().map(Projet::getNom).collect(Collectors.toList());
        if (cmbProjetMateriel != null) cmbProjetMateriel.getItems().addAll(projets);
        if (cmbProjetOuvrier != null) cmbProjetOuvrier.getItems().addAll(projets);
        if (cmbProjetRapport != null) cmbProjetRapport.getItems().addAll(projets);
    }

    @FXML private void handleAjouterMateriel() {
        try {
            String nom = txtNomMateriel.getText();
            int qte = Integer.parseInt(txtQuantiteMateriel.getText());
            String prj = cmbProjetMateriel.getValue();
            if (materielDAO.ajouterMateriel(new Materiel(nom, "Type", qte, "U", 0, prj, "F", LocalDate.now()))) {
                loadData();
                txtNomMateriel.clear();
                txtQuantiteMateriel.clear();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML private void handleAjouterOuvrier() {
        try {
            String nom = txtNomOuvrier.getText();
            String spec = txtSpecialiteOuvrier.getText();
            String prj = cmbProjetOuvrier.getValue();

            if(nom.isEmpty() || spec.isEmpty() || prj == null) return;

            // Utilisation du constructeur mis à jour de Ouvrier
            Ouvrier ouvrier = new Ouvrier(nom, "CIN", spec, "Expert", "060000", 200, prj, LocalDate.now());

            // Utilisation du Service (qui valide le salaire) au lieu du DAO direct
            if(ouvrierService.ajouterOuvrier(ouvrier)) {
                loadData();
                txtNomOuvrier.clear();
                txtSpecialiteOuvrier.clear();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML private void handleAjouterRapport() {
        try {
            String titre = txtTitreRapport.getText();
            String prj = cmbProjetRapport.getValue();
            if(titre.isEmpty() || prj == null) return;
            // Utilisation du constructeur mis à jour de Rapport
            if(rapportDAO.ajouterRapport(new Rapport(titre, prj, "Hebdomadaire"))) {
                loadData();
                txtTitreRapport.clear();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML private void handleLogout() {
        try {
            LoginController.clearCurrentUser();
            Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));
            Stage stage = (Stage) btnLogout.getScene().getWindow();
            stage.setScene(new Scene(root, 1000, 700));
        } catch (IOException e) { e.printStackTrace(); }
    }
}