package com.ihm.librairie.controleurs;

import com.ihm.librairie.GestionnaireApplication;
import com.ihm.librairie.LibrairieApp;
import com.ihm.librairie.modeles.Livre;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DetailControleur {
    @FXML private Label lbTitre;
    @FXML private Label lbAuteur;
    @FXML private Label lbEditeur;
    @FXML private Label lbAnnee;
    @FXML private Label lbGenre;
    @FXML private Label lbPrix;
    @FXML private Label lbStock;
    @FXML private TextArea taResume;
    @FXML private TextField tfQuantite;
    @FXML private Button btnAjouter;
    private final GestionnaireApplication app = GestionnaireApplication.getInstance();
    private Livre livre;

    @FXML
    private void initialize() {
        livre = app.getLivreSelectionne();
        tfQuantite.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("[0-9]{0,6}")) {
                return changement;
            }
            return null;
        }));
        if (livre == null) {
            lbTitre.setText("Sélectionnez un livre dans le catalogue.");
            btnAjouter.setDisable(true);
            tfQuantite.setDisable(true);
            return;
        }
        lbTitre.setText(livre.getTitre());
        lbAuteur.setText(livre.getAuteur());
        lbEditeur.setText(livre.getEditeur());
        lbAnnee.setText(String.valueOf(livre.getAnneeEdition()));
        lbGenre.setText(livre.getGenre());
        lbPrix.setText(LibrairieApp.prix(livre.getPrix()));
        taResume.setText(livre.getResume());
        lbStock.setText("Rupture de stock");
        if (livre.estDisponible()) {
            lbStock.setText(livre.getStock() + " exemplaire(s) disponible(s)");
        }
        btnAjouter.setDisable(!livre.estDisponible());
        tfQuantite.setDisable(!livre.estDisponible());
        tfQuantite.setText("1");
    }

    @FXML
    private void ajouterAuPanier() {
        if (app.getClientConnecte() == null) {
            LibrairieApp.afficherInformation("Connectez-vous pour ajouter ce livre à votre panier.");
            LibrairieApp.changerPage("connexion");
            return;
        }
        try {
            int quantite = Integer.parseInt(tfQuantite.getText());
            app.ajouterAuPanier(livre.getId(), quantite);
            LibrairieApp.afficherInformation("Le livre a été ajouté à votre panier.");
        } catch (NumberFormatException exception) {
            LibrairieApp.afficherErreur("Saisissez une quantité entière supérieure à zéro.");
        } catch (IllegalArgumentException exception) {
            LibrairieApp.afficherErreur(exception.getMessage());
        }
    }

    @FXML
    private void afficherCatalogue() {
        LibrairieApp.changerPage("catalogue");
    }
    @FXML
    private void afficherPanier() {
        LibrairieApp.changerPage("panier");
    }
}
