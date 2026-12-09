package com.example.tp1;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.*;
import javafx.scene.*;

public class MyFirstJavaFX extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        // Grille
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        // Dimensions
        int nbColonnes = 4;
        int nbLignes = 3;

        // Eléments
        TextField[][] matriceA = new TextField[nbLignes][nbColonnes];
        TextField[][] matriceB = new TextField[nbLignes][nbColonnes];
        TextField[][] resultat = new TextField[nbLignes][nbColonnes];

        // Matrix A
        Label titreA = new Label("Matrice A");
        titreA.setTextFill(Color.RED);
        titreA.setFont(new Font("Arial", 18));
        grid.add(titreA, 0, 0);

        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                matriceA[i][j] = new TextField("0.0");
                matriceA[i][j].setPrefWidth(100);
                grid.add(matriceA[i][j], j, i + 1);
            }
        }

        // Matrix B
        Label titreB = new Label("Matrice B");
        titreB.setTextFill(Color.BLUE);
        titreB.setFont(new Font("Arial", 18));
        grid.add(titreB, 0, nbLignes + 1);

        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                matriceB[i][j] = new TextField("0.0");
                matriceB[i][j].setPrefWidth(100);
                grid.add(matriceB[i][j], j, i + nbLignes + 2);
            }
        }

        // Bouton Calculer
        Button bouton = new Button("Calculer");
        bouton.setFont(new Font("Arial", 15));
        grid.add(bouton, 0, nbLignes * 2 + 2);

        // Résultat
        Label titreResultat = new Label("Matrice A+B");
        titreResultat.setTextFill(Color.GREEN);
        titreResultat.setFont(new Font("Arial", 18));
        grid.add(titreResultat, 0, nbLignes * 2 + 3);

        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                resultat[i][j] = new TextField("0.0");
                resultat[i][j].setPrefWidth(100);
                resultat[i][j].setAlignment(Pos.CENTER_RIGHT);
                grid.add(resultat[i][j], j, i + nbLignes * 2 + 4);
            }
        }

        // Action du bouton :
        bouton.setOnAction( e -> {
            for (int i = 0; i < nbLignes; i++) {
                for (int j = 0; j < nbColonnes; j++) {
                    double a = Double.parseDouble(matriceA[i][j].getText());
                    double b = Double.parseDouble(matriceB[i][j].getText());
                    resultat[i][j].setText(String.valueOf(a + b));
                }
            }
        });

        Scene scene1 = new Scene(grid, 600, 600);

        primaryStage.setScene(scene1);
        primaryStage.setTitle("Mon première JavaFX");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
