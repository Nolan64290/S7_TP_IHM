package com.ihm.librairie;

import java.io.IOException;
import java.util.Locale;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ButtonBar;
import javafx.stage.Stage;

public class LibrairieApp extends Application {
    private static Stage fenetre;

    @Override
    public void start(Stage stage) {
        fenetre = stage;
        fenetre.setMinWidth(1050);
        fenetre.setMinHeight(720);
        changerPage("accueil");
        fenetre.setOnCloseRequest(event -> {
            if (!confirmer("Quitter", "Voulez-vous quitter la librairie ?", "Quitter")) {
                event.consume();
            }
        });
        fenetre.show();
    }

    public static void changerPage(String page) {
        GestionnaireApplication app = GestionnaireApplication.getInstance();
        if ((page.equals("panier") || page.equals("commande") || page.equals("client"))
                && app.getClientConnecte() == null) {
            afficherInformation("Connectez-vous pour accéder à votre panier et votre espace client.");
            page = "connexion";
        }
        try {
            Parent root = FXMLLoader.load(LibrairieApp.class.getResource(page + ".fxml"));
            if (fenetre.getScene() == null) {
                fenetre.setScene(new Scene(root, 1100, 780));
            } else {
                fenetre.getScene().setRoot(root);
            }
            fenetre.setTitle("Librairie - " + page.substring(0, 1).toUpperCase() + page.substring(1));
        } catch (IOException exception) {
            afficherErreur("Impossible d'ouvrir la page « " + page + " ». Vérifiez les fichiers FXML du projet.");
            exception.printStackTrace();
        }
    }

    public static String prix(double montant) {
        return String.format(Locale.FRANCE, "%.2f €", montant);
    }

    public static void afficherErreur(String message) {
        Alert erreur = new Alert(Alert.AlertType.ERROR);
        erreur.initOwner(fenetre);
        erreur.setTitle("Erreur");
        erreur.setHeaderText(null);
        erreur.setContentText(message);
        erreur.showAndWait();
    }

    public static void afficherInformation(String message) {
        Alert information = new Alert(Alert.AlertType.INFORMATION);
        information.initOwner(fenetre);
        information.setTitle("Librairie");
        information.setHeaderText(null);
        information.setContentText(message);
        information.showAndWait();
    }

    public static boolean confirmer(String titre, String message, String action) {
        ButtonType valider = new ButtonType(action, ButtonBar.ButtonData.OK_DONE);
        ButtonType annuler = new ButtonType("Annuler", ButtonBar.ButtonData.CANCEL_CLOSE);
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION, message, valider, annuler);
        confirmation.initOwner(fenetre);
        confirmation.setTitle(titre);
        confirmation.setHeaderText(null);
        return confirmation.showAndWait().orElse(annuler) == valider;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
