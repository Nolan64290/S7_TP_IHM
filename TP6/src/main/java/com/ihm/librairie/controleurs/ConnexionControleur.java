package com.ihm.librairie.controleurs;

import com.ihm.librairie.GestionnaireApplication;
import com.ihm.librairie.LibrairieApp;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ConnexionControleur {
    @FXML private TextField tfEmailConnexion;
    @FXML private PasswordField pfConnexion;
    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfEmail;
    @FXML private PasswordField pfInscription;
    @FXML private PasswordField pfConfirmation;
    @FXML private TextField tfTelephone;
    @FXML private TextField tfAdresse;
    @FXML private TabPane onglets;
    private final GestionnaireApplication app = GestionnaireApplication.getInstance();

    @FXML
    private void initialize() {
        tfNom.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("[\\p{L}\\p{M} '\u2019-]{0,80}")) {
                return changement;
            }
            return null;
        }));
        tfPrenom.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("[\\p{L}\\p{M} '\u2019-]{0,80}")) {
                return changement;
            }
            return null;
        }));
        tfTelephone.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("\\+?[0-9 .()-]{0,24}")) {
                return changement;
            }
            return null;
        }));
    }

    @FXML
    private void connecter() {
        try {
            app.connecterClient(tfEmailConnexion.getText(), pfConnexion.getText());
            LibrairieApp.changerPage("catalogue");
        } catch (IllegalArgumentException exception) {
            LibrairieApp.afficherErreur(exception.getMessage());
        }
    }

    @FXML
    private void inscrire() {
        if (!pfInscription.getText().equals(pfConfirmation.getText())) {
            LibrairieApp.afficherErreur("Saisissez le même mot de passe dans les deux champs.");
            pfConfirmation.requestFocus();
            return;
        }
        try {
            app.inscrireClient(tfNom.getText(), tfPrenom.getText(), tfEmail.getText(), pfInscription.getText(), tfTelephone.getText(), tfAdresse.getText());
            app.connecterClient(tfEmail.getText(), pfInscription.getText());
            LibrairieApp.afficherInformation("Votre compte a été créé. Vous êtes connecté.");
            LibrairieApp.changerPage("catalogue");
        } catch (IllegalArgumentException exception) {
            LibrairieApp.afficherErreur(exception.getMessage());
        }
    }

    @FXML
    private void validerFormulaire() {
        if (onglets.getSelectionModel().getSelectedIndex() == 0) {
            connecter();
        } else {
            inscrire();
        }
    }
}
