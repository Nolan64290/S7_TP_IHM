package com.ihm.exo2;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;

public class PerimetreController {

    // Instance du modèle
    private PerimetreModele modele;

    // Références aux éléments graphiques
    @FXML
    private TextField textLongeur;

    @FXML
    private TextField textLargeur;

    @FXML
    private Label valResultat;

    // Constructeur
    public PerimetreController() {
        modele = new PerimetreModele();
    }

    // Action du bouton Calculer
    @FXML
    private void buttonCalculer(ActionEvent event) {
        double longueur = Double.parseDouble(textLongeur.getText());
        double largeur = Double.parseDouble(textLargeur.getText());
        valResultat.setText(String.valueOf(modele.calculPerimetre(longueur, largeur)));
    }

    // Action du bouton Nettoyer
    @FXML
    private void buttonNettoyer(ActionEvent event) {
        textLongeur.clear();
        textLargeur.clear();
        valResultat.setText("0.0");
    }
}