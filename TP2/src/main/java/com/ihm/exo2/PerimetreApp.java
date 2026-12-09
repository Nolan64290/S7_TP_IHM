package com.ihm.exo2;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.application.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.application.Application;
import javafx.scene.control.*;

import java.io.IOException;

public class PerimetreApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("PerimetreGUI.fxml"));

        // Création de la scène
        Scene scene = new Scene(root, 350, 150);
        stage.setTitle("Calcul Périmètre d'un rectangle");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
