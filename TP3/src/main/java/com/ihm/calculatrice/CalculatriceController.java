package com.ihm.calculatrice;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.text.Text;

public class CalculatriceController {

    @FXML
    private Text screenText;
    private CalculatriceModele modele = new CalculatriceModele();
    private double premierNombre = 0;
    private String operateur = "";
    private boolean nouveauNombre = true;
    private boolean resultatAffiche = false;

    @FXML
    private void processNumpad(ActionEvent event) {
        String chiffre = ((Button) event.getSource()).getText();
        if (resultatAffiche) {
            screenText.setText("");
            premierNombre = 0;
            operateur = "";
            resultatAffiche = false;
        }

        if (nouveauNombre) {
            screenText.setText("");
            nouveauNombre = false;
        }

        screenText.setText(screenText.getText() + chiffre);
    }

    @FXML
    private void processOperator(ActionEvent event) {
        String nouvelOperateur = ((Button) event.getSource()).getText();
        if (screenText.getText().isEmpty()) {
            return;
        }
        try {
            if (nouvelOperateur.equals("=")) {
                if (operateur.isEmpty() || nouveauNombre) {
                    return;
                }
                double deuxiemeNombre =Double.parseDouble(screenText.getText());
                String calcul = premierNombre + " " + operateur + " " + deuxiemeNombre;
                double resultat = modele.calculate(premierNombre, deuxiemeNombre, operateur);

                screenText.setText(calcul + " = " + resultat);
                premierNombre = resultat;
                operateur = "";
                nouveauNombre = true;
                resultatAffiche = true;
            } else {
                double nombreActuel = Double.parseDouble(screenText.getText());
                if (!operateur.isEmpty() && !nouveauNombre) {
                    premierNombre = modele.calculate(premierNombre, nombreActuel, operateur);
                } else if (operateur.isEmpty()) {
                    premierNombre = nombreActuel;
                }
                operateur = nouvelOperateur;
                screenText.setText(premierNombre + " " + operateur);

                nouveauNombre = true;
                resultatAffiche = false;
            }
        } catch (ArithmeticException e) {
            screenText.setText("Erreur : division par 0");
            operateur = "";
            nouveauNombre = true;
            resultatAffiche = true;
        }
    }

    @FXML
    private void processClear(ActionEvent event){
        screenText.setText("");
        premierNombre = 0;
        operateur = "";
        nouveauNombre = true;
    }
}
