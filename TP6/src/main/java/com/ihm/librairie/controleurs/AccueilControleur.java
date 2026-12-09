package com.ihm.librairie.controleurs;

import com.ihm.librairie.GestionnaireApplication;
import com.ihm.librairie.LibrairieApp;
import com.ihm.librairie.modeles.Livre;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

public class AccueilControleur {
    @FXML private ListView<Livre> lvVedette;
    private final GestionnaireApplication app = GestionnaireApplication.getInstance();

    @FXML
    private void initialize() {
        for (Livre livre : app.getCatalogueLivres()) {
            if (livre.estDisponible() && lvVedette.getItems().size() < 3) {
                lvVedette.getItems().add(livre);
            }
        }
        lvVedette.getSelectionModel().selectFirst();
    }

    @FXML
    private void voirLivre() {
        Livre livre = lvVedette.getSelectionModel().getSelectedItem();
        if (livre != null) {
            app.setLivreSelectionne(livre);
            LibrairieApp.changerPage("detail");
        }
    }

    @FXML
    private void afficherCatalogue() {
        LibrairieApp.changerPage("catalogue");
    }
}
