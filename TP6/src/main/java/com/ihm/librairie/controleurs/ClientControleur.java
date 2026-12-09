package com.ihm.librairie.controleurs;

import com.ihm.librairie.*;
import com.ihm.librairie.modeles.Client;
import com.ihm.librairie.modeles.Commande;
import com.ihm.librairie.modeles.LigneCommande;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ClientControleur {
    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfAdresse;
    @FXML private TextField tfTelephone;
    @FXML private TextField tfEmail;
    @FXML private ListView<Commande> lvCommandes;
    @FXML private TextArea taCommande;
    @FXML private Button btnAnnuler;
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
        Client client = app.getClientConnecte();
        if (client == null) {
            return;
        }
        tfNom.setText(client.getNom());
        tfPrenom.setText(client.getPrenom());
        tfEmail.setText(client.getEmail());
        tfAdresse.setText(client.getAdresse());
        tfTelephone.setText(client.getTelephone());
        lvCommandes.getSelectionModel().selectedItemProperty().addListener((observable, ancien, nouveau) -> afficherCommande());
        lvCommandes.getItems().setAll(app.getCommandesClient());
        lvCommandes.getSelectionModel().selectFirst();
        afficherCommande();
    }

    @FXML
    private void enregistrerProfil() {
        try {
            GestionnaireApplication.verifierProfil(tfNom.getText(), tfPrenom.getText(), tfAdresse.getText(), tfTelephone.getText());
            if (!LibrairieApp.confirmer("Modifier le profil", "Enregistrer les modifications de vos informations personnelles ?", "Enregistrer")) {
                return;
            }
            app.getClientConnecte().modifierProfil(tfNom.getText(), tfPrenom.getText(), tfAdresse.getText(), tfTelephone.getText());
            LibrairieApp.afficherInformation("Vos informations personnelles ont été mises à jour.");
            LibrairieApp.changerPage("client");
        } catch (IllegalArgumentException exception) {
            LibrairieApp.afficherErreur(exception.getMessage());
        }
    }

    private void afficherCommande() {
        Commande commande = lvCommandes.getSelectionModel().getSelectedItem();
        btnAnnuler.setDisable(commande == null || !commande.estAnnulable());
        taCommande.clear();
        if (commande == null) {
            return;
        }
        String texte = commande.toString() + "\nLivraison : " + commande.getAdresseLivraison() + "\n\n";
        for (LigneCommande ligne : commande.getLignesCommande()) {
            texte += ligne + "\n";
        }
        texte += "\nLivraison : " + LibrairieApp.prix(commande.getFraisLivraison())
            + "\nTotal : " + LibrairieApp.prix(commande.getTotal());
        taCommande.setText(texte);
    }

    @FXML
    private void annulerCommande() {
        Commande commande = lvCommandes.getSelectionModel().getSelectedItem();
        if (commande == null) {
            return;
        }
        if (!LibrairieApp.confirmer("Annuler une commande", "Annuler la commande n°" + commande.getId() + " ? Les exemplaires seront remis en stock.", "Annuler la commande")) {
            return;
        }
        try {
            app.annulerCommande(commande);
            lvCommandes.refresh();
            afficherCommande();
            LibrairieApp.afficherInformation("La commande a été annulée et les livres remis en stock.");
        } catch (IllegalArgumentException exception) {
            LibrairieApp.afficherErreur(exception.getMessage());
        }
    }
}
