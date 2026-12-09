package com.ihm.exo1;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class PerimetreGUI extends Application {

    @Override
    public void start(Stage stage) {

        // Création du GridPane
        GridPane grid = new GridPane();
        
        // Alignement et écart de la grid
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(5);

        // Création des éléments
        Label longueur = new Label("Longueur:");
        Label largeur = new Label("Largeur:");
        Label resultat = new Label("Résultat:");
        Label valResultat = new Label("0.0");

        TextField textLongueur = new TextField();
        TextField textLargeur = new TextField();

        Button btnCalculer = new Button("Calculer");
        Button btnNettoyer = new Button("Nettoyer");

        // Ajout de la police sur les éléments
        Font font = Font.font("Arial", FontWeight.BOLD, 15);
        longueur.setFont(font);
        largeur.setFont(font);
        resultat.setFont(font);
        valResultat.setFont(font);
        btnCalculer.setFont(font);
        btnNettoyer.setFont(font);

        // Ajout des éléments dans le GridPane
        grid.add(longueur, 0, 0);
        grid.add(textLongueur, 1, 0);
        grid.add(largeur, 0, 1);
        grid.add(textLargeur, 1, 1);
        grid.add(resultat, 0, 2);
        grid.add(valResultat, 1, 2);
        grid.add(btnCalculer, 0, 3);
        grid.add(btnNettoyer, 1, 3);

        // Alignement des contrôles utilisateurs
        GridPane.setHalignment(longueur, HPos.CENTER);
        GridPane.setHalignment(textLongueur, HPos.CENTER);
        GridPane.setHalignment(largeur, HPos.CENTER);
        GridPane.setHalignment(textLargeur, HPos.CENTER);
        GridPane.setHalignment(resultat, HPos.CENTER);
        GridPane.setHalignment(valResultat, HPos.CENTER);
        GridPane.setHalignment(btnCalculer, HPos.CENTER);
        GridPane.setHalignment(btnNettoyer, HPos.CENTER);

        // Action du bouton Calculer
        btnCalculer.setOnAction(e -> {
            double width = Double.parseDouble(textLongueur.getText());
            double height = Double.parseDouble(textLargeur.getText());
            double perimetre = 2 * (width + height);
            valResultat.setText(String.valueOf(perimetre));
        });

        // Action du bouton Nettoyer
        btnNettoyer.setOnAction(e -> {
            textLongueur.clear();
            textLargeur.clear();
            valResultat.setText("0.0");
        });

        // Création de la scène
        Scene scene = new Scene(grid, 350, 180);
        stage.setTitle("Calcul Périmètre d'un rectangle");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


