package com.ihm.librairie.controleurs;

import com.ihm.librairie.GestionnaireApplication;
import com.ihm.librairie.LibrairieApp;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class NavigationControleur {
    @FXML private Label lbClient;
    @FXML private Button btnConnexion;
    private final GestionnaireApplication app = GestionnaireApplication.getInstance();

    @FXML
    private void initialize() {
        if (app.getClientConnecte() == null) {
            lbClient.setText("Visiteur");
        } else {
            lbClient.setText(app.getClientConnecte().getPrenom() + " " + app.getClientConnecte().getNom());
            btnConnexion.setText("Se déconnecter");
        }
    }

    @FXML
    private void afficherAccueil() {
        LibrairieApp.changerPage("accueil");
    }
    @FXML
    private void afficherCatalogue() {
        LibrairieApp.changerPage("catalogue");
    }
    @FXML
    private void afficherPanier() {
        LibrairieApp.changerPage("panier");
    }
    @FXML
    private void afficherClient() {
        LibrairieApp.changerPage("client");
    }

    @FXML
    private void connecter() {
        if (app.getClientConnecte() == null) {
            LibrairieApp.changerPage("connexion");
        } else if (LibrairieApp.confirmer("Déconnexion", "Votre panier sera conservé pour votre prochaine connexion pendant cette exécution.", "Se déconnecter")) {
            app.deconnecterClient();
            LibrairieApp.changerPage("accueil");
        }
    }
}
