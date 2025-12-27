package com.baticonnect;

import com.baticonnect.utils.DBConnection;
import com.baticonnect.utils.DatabaseInitializer; // ✅ Import important
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        System.out.println("=== DÉMARRAGE BATICONNECT ===");

        // 1. Initialisation de la BDD (Création des tables + Users test)
        try {
            // C'est ici qu'on appelle votre classe DatabaseInitializer
            DatabaseInitializer.initialize();
            System.out.println("✅ Base de données prête.");
        } catch (Exception e) {
            System.err.println("⚠️ Attention (Init DB) : " + e.getMessage());
        }

        try {
            // 2. Chargement de l'interface Accueil
            String fxmlPath = "/view/accueil.fxml";
            URL fxmlUrl = getClass().getResource(fxmlPath);

            if (fxmlUrl == null) {
                throw new IOException("Fichier introuvable : " + fxmlPath +
                        "\n Vérifiez le dossier src/main/resources/view/");
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();
            Scene scene = new Scene(root, 1000, 700);

            // 3. Chargement CSS et Icône
            try {
                URL cssUrl = getClass().getResource("/styles/style.css");
                if (cssUrl != null) scene.getStylesheets().add(cssUrl.toExternalForm());

                URL iconUrl = getClass().getResource("/images/logo.png");
                if (iconUrl != null) primaryStage.getIcons().add(new Image(iconUrl.toExternalForm()));
            } catch (Exception ignored) {}

            // 4. Affichage
            primaryStage.setScene(scene);
            primaryStage.setTitle("BatiConnect - Gestion de Chantier");
            primaryStage.setResizable(true);
            primaryStage.centerOnScreen();
            primaryStage.show();

            System.out.println("✅ Application lancée avec succès !");

        } catch (Exception e) {
            e.printStackTrace();
            showErrorDialog("Erreur Fatale", e.getMessage());
        }
    }

    @Override
    public void stop() throws Exception {
        System.out.println("Arrêt de l'application.");
        DBConnection.closePool();
        super.stop();
    }

    private void showErrorDialog(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}