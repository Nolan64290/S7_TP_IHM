package com.ihm.librairie.controleurs;

import com.ihm.librairie.GestionnaireApplication;
import com.ihm.librairie.LibrairieApp;
import com.ihm.librairie.modeles.LignePanier;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PanierControleur {
    @FXML private ListView<LignePanier> lvPanier;
    @FXML private TextField tfQuantite;
    @FXML private Label lbSousTotal;
    @FXML private Label lbLivraison;
    @FXML private Label lbTotal;
    @FXML private Label lbMessage;
    @FXML private Button btnCommander;
    @FXML private Button btnSupprimer;
    private final GestionnaireApplication app = GestionnaireApplication.getInstance();
    private boolean actualisation;
    private boolean quantiteValide = true;

    @FXML
    private void initialize() {
        tfQuantite.setTextFormatter(new TextFormatter<String>(changement -> {
            if (changement.getControlNewText().matches("[0-9]{0,6}")) {
                return changement;
            }
            return null;
        }));
        lvPanier.getSelectionModel().selectedItemProperty().addListener((observable, ancien, nouveau) -> afficherQuantite());
        tfQuantite.textProperty().addListener((observable, ancien, nouveau) -> modifierQuantite());
        lvPanier.getItems().setAll(app.getPanierActuel());
        lvPanier.getSelectionModel().selectFirst();
        afficherQuantite();
        actualiserTotaux();
    }

    private void afficherQuantite() {
        actualisation = true;
        LignePanier ligne = lvPanier.getSelectionModel().getSelectedItem();
        tfQuantite.clear();
        tfQuantite.setDisable(ligne == null);
        btnSupprimer.setDisable(ligne == null);
        if (ligne != null) {
            tfQuantite.setText(String.valueOf(ligne.getQuantite()));
        }
        actualisation = false;
        quantiteValide = true;
        lbMessage.setText("");
        actualiserTotaux();
    }

    private void modifierQuantite() {
        if (actualisation) {
            return;
        }
        LignePanier ligne = lvPanier.getSelectionModel().getSelectedItem();
        if (ligne == null) {
            return;
        }
        quantiteValide = false;
        try {
            int quantite = Integer.parseInt(tfQuantite.getText());
            app.modifierQuantite(ligne.getLivreId(), quantite);
            quantiteValide = true;
            lbMessage.setText("");
            lvPanier.refresh();
        } catch (NumberFormatException exception) {
            lbMessage.setText("Saisissez une quantité entière supérieure à zéro. Le dernier total valide est conservé.");
        } catch (IllegalArgumentException exception) {
            lbMessage.setText(exception.getMessage() + " Le dernier total valide est conservé.");
        }
        actualiserTotaux();
    }

    private void actualiserTotaux() {
        lbSousTotal.setText(LibrairieApp.prix(app.calculerSousTotalPanier()));
        lbLivraison.setText(LibrairieApp.prix(app.calculerFraisLivraison()));
        lbTotal.setText(LibrairieApp.prix(app.calculerTotalPanier()));
        btnCommander.setDisable(app.getPanierActuel().isEmpty() || !quantiteValide);
    }

    @FXML
    private void supprimerArticle() {
        LignePanier ligne = lvPanier.getSelectionModel().getSelectedItem();
        if (ligne != null && LibrairieApp.confirmer("Supprimer un article", "Retirer « " + ligne.getTitreLivre() + " » du panier ?", "Retirer")) {
            app.supprimerDuPanier(ligne.getLivreId());
            lvPanier.getItems().setAll(app.getPanierActuel());
            lvPanier.getSelectionModel().selectFirst();
            afficherQuantite();
            actualiserTotaux();
        }
    }

    @FXML
    private void commander() {
        LibrairieApp.changerPage("commande");
    }
    @FXML
    private void afficherCatalogue() {
        LibrairieApp.changerPage("catalogue");
    }
}
