package com.ihm.simulateur;

import java.util.Locale;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SimulateurControleur {
    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfVille;
    @FXML private TextField tfAge;
    @FXML private TextField tfSalaire;

    @FXML private TextField tfDureeMax;
    @FXML private TextField tfCreditMax;
    @FXML private TextField tfMensualiteMax;

    @FXML private Slider sliderDuree;
    @FXML private Slider sliderMensualite;

    @FXML private Label lblDureeSelectionnee;
    @FXML private Label lblMensualiteSelectionnee;

    @FXML private TextField tfMontantFinal;
    @FXML private TextField tfDureeFinale;
    @FXML private TextField tfMensualiteFinale;

    @FXML private Label lblDureeMax;
    @FXML private Label lblMensualiteMax;

    @FXML private Label lblDureeMin;
    @FXML private Label lblMensualiteMin;

    private final SimulateurModele modele = new SimulateurModele();

    private int dureeMax;
    private double creditMax;
    private double mensualiteMax;
    private boolean calculEffectue = false;

    @FXML
    private void initialize() {
        TextFormatter<String> lettresUniquement =
                new TextFormatter<>(changement -> {
                    if (changement.getControlNewText().matches("[\\p{L}\\p{M} '’-]*")) {
                        return changement;
                    }
                    return null;
                });

        tfNom.setTextFormatter(lettresUniquement);

        tfPrenom.setTextFormatter(
                new TextFormatter<>(changement -> {
                    if (changement.getControlNewText()
                            .matches("[\\p{L}\\p{M} '’-]*")) {
                        return changement;
                    }
                    return null;
                })
        );

        tfVille.setTextFormatter(
                new TextFormatter<>(changement -> {
                    if (changement.getControlNewText()
                            .matches("[\\p{L}\\p{M} '’-]*")) {
                        return changement;
                    }
                    return null;
                })
        );

        tfAge.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("[0-9]*")) {
                return changement;
            }
            return null;
        }));

        tfSalaire.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("[0-9]*([.,][0-9]*)?")) {
                return changement;
            }
            return null;
        }));

        tfDureeMax.setEditable(false);
        tfCreditMax.setEditable(false);
        tfMensualiteMax.setEditable(false);
        tfMontantFinal.setEditable(false);
        tfDureeFinale.setEditable(false);
        tfMensualiteFinale.setEditable(false);

        sliderDuree.valueProperty().addListener((obs, ancien, nouveau) -> {
            int duree = (int) Math.round(nouveau.doubleValue());
            lblDureeSelectionnee.setText(duree + " mois");
            if (calculEffectue) {
                calculerParDuree();
            }
        });
        sliderMensualite.valueProperty().addListener((obs, ancien, nouveau) -> {
            double mensualite = nouveau.doubleValue();
            lblMensualiteSelectionnee.setText(String.format(Locale.FRANCE, "%.2f €", mensualite));
            if (calculEffectue) {
                calculerParMensualite();
            }
        });
    }

    private boolean verifierChamps() {
        if (tfNom.getText().isBlank() || tfPrenom.getText().isBlank() || tfVille.getText().isBlank() || tfAge.getText().isBlank() || tfSalaire.getText().isBlank()) {
            afficherErreur("Veuillez remplir tous les champs obligatoires.");
            return false;
        }
        return true;
    }

    private boolean verifierConditions() {
        int age;
        double salaire;
        try {
            age = Integer.parseInt(tfAge.getText());
            salaire = Double.parseDouble(tfSalaire.getText().replace(',', '.'));
        } catch (NumberFormatException exception) {
            afficherErreur("Veuillez saisir un âge et un salaire valides.");
            return false;
        }
        if (age < 18) {
            afficherErreur("Vous devez avoir au moins 18 ans pour obtenir un crédit.");
            return false;
        }
        if (age >= 62) {
            afficherErreur("Votre âge ne permet pas de bénéficier d'une durée de crédit positive.");
            return false;
        }
        if (salaire < 2000) {
            afficherErreur("Le salaire minimum pour obtenir un crédit est de 2000 €.");
            return false;
        }
        return true;
    }

    @FXML
    private void calculerCredit() {
        System.out.println("Bouton calculer cliqué !");
        if (!verifierChamps() || !verifierConditions()) {
            return;
        }
        int age = Integer.parseInt(tfAge.getText());
        double salaire = Double.parseDouble(tfSalaire.getText().replace(',', '.'));

        dureeMax = modele.calculerDureeMax(age);
        creditMax = modele.calculerCreditMax(dureeMax, salaire);
        mensualiteMax = modele.calculerMensualiteMax(creditMax, dureeMax);

        tfDureeMax.setText(String.valueOf(dureeMax));
        tfCreditMax.setText(String.format(Locale.FRANCE, "%.2f €", creditMax));
        tfMensualiteMax.setText(String.format(Locale.FRANCE, "%.2f €", mensualiteMax));

        calculEffectue = true;

        sliderDuree.setMin(1);
        sliderDuree.setMax(dureeMax);
        sliderDuree.setValue(dureeMax);
        sliderDuree.setMajorTickUnit(12);
        sliderDuree.setDisable(false);
        lblDureeMin.setText("1 mois");
        lblDureeMax.setText(dureeMax + " mois");

        double maxMensualite = Math.max(creditMax, mensualiteMax);
        sliderMensualite.setMax(maxMensualite);
        sliderMensualite.setMin(mensualiteMax);
        sliderMensualite.setValue(mensualiteMax);
        sliderMensualite.setMajorTickUnit(500);
        sliderMensualite.setDisable(false);
        lblMensualiteMin.setText(String.format(Locale.FRANCE, "%.2f €", mensualiteMax));
        lblMensualiteMax.setText(String.format(Locale.FRANCE, "%.2f €", maxMensualite));

        calculerParDuree();

        tfMontantFinal.clear();
        tfDureeFinale.clear();
        tfMensualiteFinale.clear();

        afficherInformation("Votre capacité de crédit a été calculée.");
    }

    @FXML
    private void calculerParDuree() {
        int duree = (int) Math.round(sliderDuree.getValue());
        if (duree < 1 || duree > dureeMax) {
            return;
        }
        double montant = modele.calculerCreditSelonDuree(
                duree, mensualiteMax
        );
        afficherResultats(montant, duree, mensualiteMax);
    }

    @FXML
    private void calculerParMensualite() {
        double mensualite = sliderMensualite.getValue();
        if (mensualite < mensualiteMax) {
            return;
        }
        int duree = modele.calculerDureeSelonMensualite(
                creditMax, mensualite
        );
        if (duree < 1) {
            return;
        }
        double montant = modele.calculerCreditSelonMensualite(
                duree, mensualite
        );
        afficherResultats(montant, duree, mensualite);
    }

    private void afficherResultats(double montant, int duree, double mensualite) {
        tfMontantFinal.setText(String.format(Locale.FRANCE, "%.2f €", montant));
        tfDureeFinale.setText(String.valueOf(duree));
        tfMensualiteFinale.setText(String.format(Locale.FRANCE, "%.2f €", mensualite));
    }

    private void afficherErreur(String message) {
        Alert erreur = new Alert(Alert.AlertType.ERROR);
        erreur.setTitle("Erreur");
        erreur.setHeaderText(null);
        erreur.setContentText(message);
        erreur.showAndWait();
    }

    private void afficherInformation(String message) {
        Alert information = new Alert(Alert.AlertType.INFORMATION);
        information.setTitle("Simulation de crédit");
        information.setHeaderText(null);
        information.setContentText(message);
        information.showAndWait();
    }

    @FXML
    private void reinitialiser() {
        tfNom.clear();
        tfPrenom.clear();
        tfVille.clear();
        tfAge.clear();
        tfSalaire.clear();
        tfDureeMax.clear();
        tfCreditMax.clear();
        tfMensualiteMax.clear();
        sliderDuree.setValue(1);
        sliderMensualite.setValue(0);
        sliderDuree.setDisable(true);
        sliderMensualite.setDisable(true);
        lblDureeSelectionnee.setText("1 mois");
        lblMensualiteSelectionnee.setText("0,00 €");
        tfMontantFinal.clear();
        tfDureeFinale.clear();
        tfMensualiteFinale.clear();
        dureeMax = 0;
        creditMax = 0;
        mensualiteMax = 0;
        calculEffectue = false;
        sliderDuree.setMin(1);
        sliderDuree.setMax(1);
        sliderDuree.setValue(1);
        sliderDuree.setDisable(true);
        sliderMensualite.setMin(0);
        sliderMensualite.setMax(1);
        sliderMensualite.setValue(0);
        sliderMensualite.setDisable(true);
        lblDureeSelectionnee.setText("1 mois");
        lblMensualiteSelectionnee.setText("0,00 €");
        lblDureeMin.setText("1 mois");
        lblDureeMax.setText("0 mois");
        lblMensualiteMin.setText("0,00 €");
        lblMensualiteMax.setText("0,00 €");
    }

    public boolean confirmerFermeture() {
        ButtonType oui = new ButtonType("Oui", ButtonBar.ButtonData.YES);
        ButtonType non = new ButtonType("Non", ButtonBar.ButtonData.CANCEL_CLOSE);

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous quitter le simulateur de crédit ?", oui, non);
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

    @FXML
    private void valider() {
        if (!calculEffectue) {
            afficherErreur("Veuillez d'abord calculer votre capacité de crédit.");
            return;
        }
        if (tfMontantFinal.getText().isBlank()) {
            afficherErreur("Veuillez effectuer une simulation avant de valider.");
            return;
        }

        String message = "Simulation validée avec succès !\n\n" + "Informations du client :\n" + "Nom : " + tfNom.getText() + "\n" + "Prénom : " + tfPrenom.getText() + "\n" + "Ville : " + tfVille.getText() + "\n\n" + "Résultats de la simulation :\n" + "Montant total : " + tfMontantFinal.getText() + "\n" + "Durée : " + tfDureeFinale.getText() + " mois\n" + "Mensualité : " + tfMensualiteFinale.getText();
        Alert confirmation = new Alert(Alert.AlertType.INFORMATION);

        confirmation.setTitle("Simulation validée");
        confirmation.setHeaderText("Félicitations !");
        confirmation.setContentText(message);

        confirmation.showAndWait();
        reinitialiser();
    }
}