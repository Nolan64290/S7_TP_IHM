package com.ihm.librairie.controleurs;

import java.util.ArrayList;

import com.ihm.librairie.GestionnaireApplication;
import com.ihm.librairie.LibrairieApp;
import com.ihm.librairie.modeles.Livre;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CatalogueControleur {
    @FXML private TextField tfRecherche;
    @FXML private ComboBox<String> cbGenre;
    @FXML private ComboBox<String> cbTri;
    @FXML private ListView<Livre> lvLivres;
    @FXML private Label lbResultats;
    @FXML private Button btnVoirLivre;
    private final GestionnaireApplication app = GestionnaireApplication.getInstance();

    @FXML
    private void initialize() {
        ArrayList<String> genres = new ArrayList<>();
        for (Livre livre : app.getCatalogueLivres()) {
            if (!genres.contains(livre.getGenre())) {
                genres.add(livre.getGenre());
            }
        }
        genres.sort(String::compareToIgnoreCase);
        cbGenre.getItems().add("Tous les genres");
        cbGenre.getItems().addAll(genres);
        cbGenre.getSelectionModel().selectFirst();
        cbTri.getItems().setAll("Titre", "Auteur", "Prix croissant", "Prix décroissant", "Publication récente", "Publication ancienne");
        cbTri.getSelectionModel().selectFirst();
        tfRecherche.textProperty().addListener((observable, ancien, nouveau) -> rechercher());
        rechercher();
    }

    @FXML
    private void rechercher() {
        if (cbGenre.getValue() == null || cbTri.getValue() == null) {
            return;
        }
        lvLivres.getItems().setAll(app.filtrerLivres(tfRecherche.getText(), cbGenre.getValue(), cbTri.getValue()));
        lvLivres.getSelectionModel().selectFirst();
        lbResultats.setText(lvLivres.getItems().size() + " livre(s) trouvé(s)");
        btnVoirLivre.setDisable(lvLivres.getItems().isEmpty());
    }

    @FXML
    private void reinitialiser() {
        tfRecherche.clear();
        cbGenre.getSelectionModel().selectFirst();
        cbTri.getSelectionModel().selectFirst();
        rechercher();
    }

    @FXML
    private void voirLivre() {
        Livre livre = lvLivres.getSelectionModel().getSelectedItem();
        if (livre != null) {
            app.setLivreSelectionne(livre);
            LibrairieApp.changerPage("detail");
        }
    }
}
