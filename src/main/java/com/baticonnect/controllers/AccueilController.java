package com.baticonnect.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import java.io.IOException;

public class AccueilController {
    @FXML private ImageView logoImage;
    @FXML private Button startButton;

    @FXML
    public void initialize() {
        makeLogoCircular();
    }

    private void makeLogoCircular() {
        if (logoImage != null) {
            double radius = 60;
            Circle clip = new Circle(radius, radius, radius);
            logoImage.setClip(clip);
        }
    }

    @FXML
    private void handleStartButton() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
            Parent loginRoot = loader.load();
            Scene loginScene = new Scene(loginRoot, 1000, 700);

            try {
                String css = getClass().getResource("/styles/style.css").toExternalForm();
                loginScene.getStylesheets().add(css);
            } catch (Exception e) {
                System.out.println("CSS non trouvé");
            }

            Stage currentStage = (Stage) startButton.getScene().getWindow();
            currentStage.setScene(loginScene);
            currentStage.setTitle("BatiConnect - Connexion");
            currentStage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}