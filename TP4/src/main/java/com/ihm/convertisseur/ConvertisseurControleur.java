package com.ihm.convertisseur;

import java.util.Locale;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ConvertisseurControleur {
    @FXML private RadioButton devise;
    @FXML private RadioButton mesure;
    @FXML private RadioButton temperature;
    @FXML private ComboBox<String> uniteDepart;
    @FXML private ComboBox<String> uniteArrivee;
    @FXML private TextField valeurSaisie;
    @FXML private TextField resultat;
    @FXML private CheckBox nombreNegatif;

    private final ConvertisseurModele modele = new ConvertisseurModele();

    @FXML
    private void initialize() {
        valeurSaisie.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("[0-9]*([.,][0-9]*)?")) {
                return changement;
            }
            return null;
        }));
        valeurSaisie.textProperty().addListener(
            (observable, ancien, nouveau) -> changerSaisie()
        );
        changerType();
    }

    @FXML
    private void changerType() {
        if (devise.isSelected()) {
            uniteDepart.getItems().setAll("Dollars", "Euros");
            valeurSaisie.clear();
        } else if (mesure.isSelected()) {
            uniteDepart.getItems().setAll("Mètres", "Verges");
            valeurSaisie.clear();
        } else {

            uniteDepart.getItems().setAll("Celsius", "Fahrenheit");
            valeurSaisie.clear();
        }
        nombreNegatif.setSelected(false);
        nombreNegatif.setDisable(!temperature.isSelected());
        uniteDepart.getSelectionModel().selectFirst();
        changerDepart();
        changerSaisie();
    }

    @FXML
    private void changerDepart() {
        uniteArrivee.getItems().clear();
        for (String unite : uniteDepart.getItems()) {
            if (!unite.equals(uniteDepart.getValue())) {
                uniteArrivee.getItems().add(unite);
            }
        }
        uniteArrivee.getSelectionModel().selectFirst();
        resultat.clear();
    }

    @FXML
    private void changerSaisie() {
        resultat.clear();
        if(temperature.isSelected()){
            valeurSaisie.setStyle("-fx-text-fill: green;");
            if (nombreNegatif.isSelected() && valeurSaisie.getText().matches(".*[1-9].*")) {
                valeurSaisie.setStyle("-fx-text-fill: red;");
            }
        } else {
            valeurSaisie.setStyle("-fx-text-fill: black;");
        }
    }

    @FXML
    private void convertir() {
        try {
            double valeur = Double.parseDouble(valeurSaisie.getText().replace(',', '.'));
            if (nombreNegatif.isSelected()) {
                valeur = -valeur;
            }

            double conversion;
            String depart = uniteDepart.getValue();
            if (devise.isSelected()) {
                if(depart.equals("Dollars")){
                    conversion = modele.convertirDeviseInv(valeur);
                } else {
                    conversion = modele.convertirDevise(valeur);
                }
            } else if (mesure.isSelected()) {
                if(depart.equals("Mètres")){
                    conversion = modele.convertirMesureInv(valeur);
                } else {
                    conversion = modele.convertirMesure(valeur);
                }
            } else {
                if(depart.equals("Celsius")){
                    conversion = modele.convertirTemperatureInv(valeur);
                } else {
                    conversion = modele.convertirTemperature(valeur);
                }
            }

            if (!Double.isFinite(valeur) || !Double.isFinite(conversion)) {
                throw new NumberFormatException();
            }
            resultat.setText(String.format(Locale.FRANCE, "%.2f", conversion));
            if(temperature.isSelected()){
                resultat.setStyle("-fx-text-fill: green;");
                if (conversion < 0) {
                    resultat.setStyle("-fx-text-fill: red;");
                }
            } else {
                resultat.setStyle("-fx-text-fill: black");
            }
        } catch (NumberFormatException exception) {
            Alert erreur = new Alert(Alert.AlertType.ERROR);
            erreur.setTitle("Erreur");
            erreur.setHeaderText(null);
            erreur.setContentText("Saisissez un nombre valide.");
            erreur.showAndWait();
        }
    }

    public boolean confirmerFermeture() {
        ButtonType oui = new ButtonType("Oui", ButtonBar.ButtonData.YES);
        ButtonType non = new ButtonType("Non", ButtonBar.ButtonData.CANCEL_CLOSE);
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous quitter le convertisseur ?", oui, non);
        confirmation.setTitle("Quitter");
        confirmation.setHeaderText(null);
        return confirmation.showAndWait().orElse(non) == oui;
    }

    @FXML
    private void quitter() {
        if (confirmerFermeture()) {
            Platform.exit();
        }
    }
}