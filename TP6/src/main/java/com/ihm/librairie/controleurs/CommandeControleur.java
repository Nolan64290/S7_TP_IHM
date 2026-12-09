package com.ihm.librairie.controleurs;

import com.ihm.librairie.modeles.Client;
import com.ihm.librairie.GestionnaireApplication;
import com.ihm.librairie.LibrairieApp;
import com.ihm.librairie.modeles.LignePanier;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CommandeControleur {
    @FXML private Label lbClient;
    @FXML private ListView<LignePanier> lvRecapitulatif;
    @FXML private TextField tfAdresse;
    @FXML private Label lbSousTotal;
    @FXML private Label lbLivraison;
    @FXML private Label lbTotal;
    @FXML private Button btnValider;
    private final GestionnaireApplication app = GestionnaireApplication.getInstance();

    @FXML
    private void initialize() {
        Client client = app.getClientConnecte();
        if (client == null) {
            btnValider.setDisable(true);
            return;
        }
        lbClient.setText(client.getPrenom() + " " + client.getNom() + " - " + client.getEmail());
        tfAdresse.setText(client.getAdresse());
        lvRecapitulatif.getItems().setAll(app.getPanierActuel());
        lbSousTotal.setText(LibrairieApp.prix(app.calculerSousTotalPanier()));
        lbLivraison.setText(LibrairieApp.prix(app.calculerFraisLivraison()));
        lbTotal.setText(LibrairieApp.prix(app.calculerTotalPanier()));
        btnValider.setDisable(app.getPanierActuel().isEmpty());
    }

    @FXML
    private void validerCommande() {
        if (tfAdresse.getText().strip().length() < 6 || tfAdresse.getText().length() > 200) {
            LibrairieApp.afficherErreur("Saisissez une adresse complète de 6 à 200 caractères.");
            tfAdresse.requestFocus();
            return;
        }
        if (!LibrairieApp.confirmer("Confirmer la commande", "Confirmer votre commande de " + LibrairieApp.prix(app.calculerTotalPanier()) + " à l'adresse « " + tfAdresse.getText().strip() + " » ?", "Commander")) {
            return;
        }
        try {
            app.passerCommande(app.getClientConnecte().getId(), tfAdresse.getText());
            LibrairieApp.afficherInformation("Votre commande est enregistrée avec le statut En attente. Retrouvez-la dans votre espace client.");
            LibrairieApp.changerPage("client");
        } catch (IllegalArgumentException exception) {
            LibrairieApp.afficherErreur(exception.getMessage());
        }
    }

    @FXML
    private void afficherPanier() {
        LibrairieApp.changerPage("panier");
    }
}
