package com.ihm.librairie;

import com.ihm.librairie.modeles.*;

import java.util.ArrayList;
import java.util.Locale;

public class GestionnaireApplication {
    private static GestionnaireApplication instance;
    private ArrayList<Livre> catalogueLivres;
    private ArrayList<Client> clientsInscrits;
    private ArrayList<LignePanier> panierActuel;
    private ArrayList<Commande> historiqueCommandes;
    private Client clientConnecte;
    private Livre livreSelectionne;

    private int prochainClientId = 1;
    private int prochaineCommandeId = 1;

    private GestionnaireApplication() {
        catalogueLivres = new ArrayList<>();
        clientsInscrits = new ArrayList<>();
        panierActuel = new ArrayList<>();
        historiqueCommandes = new ArrayList<>();
        initialiserDonneesTest();
    }

    public static GestionnaireApplication getInstance() {
        if (instance == null) {
            instance = new GestionnaireApplication();
        }
        return instance;
    }

    public ArrayList<Livre> getCatalogueLivres() {
        return new ArrayList<>(catalogueLivres);
    }
    public ArrayList<Client> getClientsInscrits() {
        return new ArrayList<>(clientsInscrits);
    }
    public ArrayList<LignePanier> getPanierActuel() {
        return new ArrayList<>(panierActuel);
    }
    public ArrayList<Commande> getHistoriqueCommandes() {
        return new ArrayList<>(historiqueCommandes);
    }
    public Client getClientConnecte() {
        return clientConnecte;
    }
    public Livre getLivreSelectionne() {
        return livreSelectionne;
    }
    public void setLivreSelectionne(Livre livre) {
        livreSelectionne = livre;
    }

    public static void verifierProfil(String nom, String prenom, String adresse, String telephone) {
        if (!nom.matches("[\\p{L}\\p{M} '\u2019-]{1,80}") || nom.isBlank()
                || !prenom.matches("[\\p{L}\\p{M} '\u2019-]{1,80}") || prenom.isBlank()) {
            throw new IllegalArgumentException("Renseignez le nom et le prénom avec des lettres, espaces, apostrophes ou tirets.");
        }
        if (adresse.strip().length() < 6 || adresse.length() > 200) {
            throw new IllegalArgumentException("Saisissez une adresse complète de 6 à 200 caractères.");
        }
        String chiffres = telephone.replaceAll("[ +.()-]", "");
        if (!telephone.matches("\\+?[0-9 .()-]+") || !chiffres.matches("[0-9]{8,15}")) {
            throw new IllegalArgumentException("Le téléphone doit contenir de 8 à 15 chiffres, avec un + éventuel au début.");
        }
    }

    public void inscrireClient(String nom, String prenom, String email, String password, String telephone, String adresse) {
        verifierProfil(nom, prenom, adresse, telephone);
        email = email.strip().toLowerCase(Locale.ROOT);
        if (email.length() > 254 || !email.matches("[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+")) {
            throw new IllegalArgumentException("Saisissez un email valide, par exemple nom@exemple.fr.");
        }
        if (password.isBlank() || password.length() < 6 || password.length() > 100) {
            throw new IllegalArgumentException("Le mot de passe doit contenir de 6 à 100 caractères.");
        }
        for (Client client : clientsInscrits) {
            if (client.getEmail().equals(email)) {
                throw new IllegalArgumentException("Un compte existe déjà avec cet email. Connectez-vous.");
            }
        }
        Client client = new Client(prochainClientId++, nom.strip(), prenom.strip(), email, password, telephone.strip(), adresse.strip());
        clientsInscrits.add(client);
    }

    public void connecterClient(String email, String password) {
        for (Client client : clientsInscrits) {
            if (client.getEmail().equalsIgnoreCase(email.strip()) && client.getPassword().equals(password)) {
                deconnecterClient();
                if (client.seConnecter()) {
                    clientConnecte = client;
                    panierActuel.addAll(client.getPanierSauvegarde());
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Vérifiez votre email et votre mot de passe.");
    }

    public void deconnecterClient() {
        if (clientConnecte != null) {
            clientConnecte.getPanierSauvegarde().clear();
            clientConnecte.getPanierSauvegarde().addAll(panierActuel);
            clientConnecte.seDeconnecter();
        }
        panierActuel.clear();
        clientConnecte = null;
    }

    private void verifierConnexion() {
        if (clientConnecte == null) {
            throw new IllegalArgumentException("Connectez-vous pour utiliser votre panier et votre espace client.");
        }
    }

    public Livre trouverLivre(int id) {
        for (Livre livre : catalogueLivres) {
            if (livre.getId() == id) {
                return livre;
            }
        }
        throw new IllegalArgumentException("Ce livre est introuvable.");
    }

    public ArrayList<Livre> rechercherLivres(String recherche) {
        ArrayList<Livre> resultats = new ArrayList<>();
        recherche = recherche.strip().toLowerCase(Locale.ROOT);
        for (Livre livre : catalogueLivres) {
            String texte = livre.getTitre() + " " + livre.getAuteur() + " " + livre.getEditeur() + " " + livre.getGenre();
            if (texte.toLowerCase(Locale.ROOT).contains(recherche)) {
                resultats.add(livre);
            }
        }
        return resultats;
    }

    public ArrayList<Livre> filtrerLivres(String recherche, String genre, String tri) {
        ArrayList<Livre> livres = rechercherLivres(recherche);
        if (!genre.equals("Tous les genres")) {
            livres.removeIf(livre -> !livre.getGenre().equals(genre));
        }
        switch (tri) {
            case "Prix croissant" -> livres.sort((a, b) -> Double.compare(a.getPrix(), b.getPrix()));
            case "Prix décroissant" -> livres.sort((a, b) -> Double.compare(b.getPrix(), a.getPrix()));
            case "Auteur" -> livres.sort((a, b) -> a.getAuteur().compareToIgnoreCase(b.getAuteur()));
            case "Publication récente" -> livres.sort((a, b) -> Integer.compare(b.getAnneeEdition(), a.getAnneeEdition()));
            case "Publication ancienne" -> livres.sort((a, b) -> Integer.compare(a.getAnneeEdition(), b.getAnneeEdition()));
            default -> livres.sort((a, b) -> a.getTitre().compareToIgnoreCase(b.getTitre()));
        }
        return livres;
    }

    public void ajouterAuPanier(int livreId, int quantite) {
        verifierConnexion();
        Livre livre = trouverLivre(livreId);
        for (LignePanier ligne : panierActuel) {
            if (ligne.getLivreId() == livreId) {
                if (quantite <= 0 || quantite > livre.getStock() - ligne.getQuantite()) {
                    throw new IllegalArgumentException("La quantité cumulée dépasse le stock de " + livre.getStock() + " exemplaire(s).");
                }
                ligne.setQuantite(ligne.getQuantite() + quantite);
                return;
            }
        }
        if (quantite <= 0 || quantite > livre.getStock()) {
            throw new IllegalArgumentException("Choisissez une quantité entre 1 et " + livre.getStock() + ".");
        }
        panierActuel.add(new LignePanier(livreId, livre.getTitre(), quantite, livre.getPrix()));
    }

    public void modifierQuantite(int livreId, int quantite) {
        verifierConnexion();
        Livre livre = trouverLivre(livreId);
        if (quantite <= 0 || quantite > livre.getStock()) {
            throw new IllegalArgumentException("Choisissez une quantité entre 1 et " + livre.getStock() + ".");
        }
        for (LignePanier ligne : panierActuel) {
            if (ligne.getLivreId() == livreId) {
                ligne.setQuantite(quantite);
                return;
            }
        }
        throw new IllegalArgumentException("Sélectionnez un article du panier.");
    }

    public void supprimerDuPanier(int livreId) {
        verifierConnexion();
        panierActuel.removeIf(ligne -> ligne.getLivreId() == livreId);
    }

    public double calculerSousTotalPanier() {
        double total = 0;
        for (LignePanier ligne : panierActuel) {
            total += ligne.calculerSousTotal();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double calculerFraisLivraison() {
        if (panierActuel.isEmpty()) {
            return 0;
        }
        return 4.90;
    }

    public double calculerTotalPanier() {
        return Math.round((calculerSousTotalPanier() + calculerFraisLivraison()) * 100.0) / 100.0;
    }

    public synchronized void passerCommande(int clientId, String adresse) {
        verifierConnexion();
        if (clientId != clientConnecte.getId()) {
            throw new IllegalArgumentException("La commande doit appartenir au client connecté.");
        }
        if (panierActuel.isEmpty()) {
            throw new IllegalArgumentException("Ajoutez au moins un livre au panier.");
        }
        if (adresse.strip().length() < 6 || adresse.length() > 200) {
            throw new IllegalArgumentException("Renseignez une adresse de livraison complète de 6 à 200 caractères.");
        }
        for (LignePanier ligne : panierActuel) {
            Livre livre = trouverLivre(ligne.getLivreId());
            if (ligne.getQuantite() <= 0 || ligne.getQuantite() > livre.getStock()) {
                throw new IllegalArgumentException("Le stock de « " + livre.getTitre() + " » a changé. Ajustez le panier.");
            }
        }
        Commande commande = new Commande(prochaineCommandeId++, clientId, adresse.strip(), calculerFraisLivraison());
        for (LignePanier ligne : panierActuel) {
            commande.ajouterLigne(new LigneCommande(ligne.getLivreId(), ligne.getTitreLivre(), ligne.getQuantite(), ligne.getPrixUnitaire()));
        }
        for (LignePanier ligne : panierActuel) {
            trouverLivre(ligne.getLivreId()).diminuerStock(ligne.getQuantite());
        }
        historiqueCommandes.add(commande);
        panierActuel.clear();
        clientConnecte.getPanierSauvegarde().clear();
    }

    public ArrayList<Commande> getCommandesClient() {
        verifierConnexion();
        ArrayList<Commande> commandes = new ArrayList<>();
        for (int i = historiqueCommandes.size() - 1; i >= 0; i--) {
            Commande commande = historiqueCommandes.get(i);
            if (commande.getClientId() == clientConnecte.getId()) {
                commandes.add(commande);
            }
        }
        return commandes;
    }

    public synchronized void annulerCommande(Commande commande) {
        verifierConnexion();
        if (!historiqueCommandes.contains(commande) || commande.getClientId() != clientConnecte.getId() || !commande.estAnnulable()) {
            throw new IllegalArgumentException("Seule une de vos commandes non expédiées peut être annulée.");
        }
        commande.changerStatut("Annulée");
        for (LigneCommande ligne : commande.getLignesCommande()) {
            trouverLivre(ligne.getLivreId()).augmenterStock(ligne.getQuantite());
        }
    }

    private void initialiserDonneesTest() {
        catalogueLivres.add(new Livre(1, "La Horde du Contrevent", "Alain Damasio", "La Volte", 18.90, 6, "Dans un monde balayé par des vents violents, une équipe de marcheurs remonte le vent pour découvrir son origine.", 2004, "Science-fiction"));
        catalogueLivres.add(new Livre(2, "Le Nom du vent", "Patrick Rothfuss", "Bragelonne", 16.90, 4, "Kvothe raconte son enfance difficile, son apprentissage de la magie et sa quête de vérité.", 2007, "Fantasy"));
        catalogueLivres.add(new Livre(3, "Shutter Island", "Dennis Lehane", "Rivages", 9.90, 7, "Deux marshals enquêtent sur la disparition mystérieuse d'une patiente dans un hôpital psychiatrique isolé.", 2003, "Thriller"));
        catalogueLivres.add(new Livre(4, "La Vie devant soi", "Romain Gary", "Mercure de France", 8.50, 5, "Dans le Paris populaire, le jeune Momo grandit auprès de Madame Rosa, une ancienne prostituée.", 1975, "Roman"));
        catalogueLivres.add(new Livre(5, "Ubik", "Philip K. Dick", "J'ai Lu", 7.90, 9, "Dans un futur étrange, un groupe d'employés découvre que la réalité semble progressivement se désagréger.", 1969, "Science-fiction"));
        catalogueLivres.add(new Livre(6, "Le Parfum", "Patrick Süskind", "Fayard", 10.90, 3, "Au XVIIIe siècle, un homme doté d'un odorat exceptionnel développe une obsession pour les parfums humains.", 1985, "Fantastique"));
        catalogueLivres.add(new Livre(7, "La Maison des feuilles", "Mark Z. Danielewski", "Denoël", 24.90, 2, "Une famille découvre que sa maison cache un espace intérieur bien plus vaste et inquiétant que ses dimensions extérieures.", 2000, "Horreur"));
        catalogueLivres.add(new Livre(8, "Les Furtifs", "Alain Damasio", "La Volte", 21.00, 5, "Dans une société hyperconnectée, des créatures insaisissables semblent échapper à toute surveillance.", 2019, "Science-fiction"));
        catalogueLivres.add(new Livre(9, "Kafka sur le rivage", "Haruki Murakami", "Belfond", 12.90, 8, "Un adolescent en fuite et un vieil homme mystérieux vivent deux destins qui se croisent de façon énigmatique.", 2002, "Littérature étrangère"));
        catalogueLivres.add(new Livre(10, "Le Dernier Jour d'un condamné", "Victor Hugo", "Charles Gosselin", 6.90, 0, "Un homme condamné à mort raconte ses dernières pensées et son angoisse face à l'exécution.", 1829, "Roman"));

        inscrireClient("Martin", "Camille", "demo@exemple.fr", "demo123", "0612345678", "10 rue des Livres, 64000 Pau");
        connecterClient("demo@exemple.fr", "demo123");

        // Commande 1
        ajouterAuPanier(1, 1);
        ajouterAuPanier(3, 2);
        ajouterAuPanier(5, 1);
        passerCommande(clientConnecte.getId(), clientConnecte.getAdresse());
        // Commande 2
        ajouterAuPanier(2, 1);
        ajouterAuPanier(4, 2);
        ajouterAuPanier(9, 1);
        passerCommande(clientConnecte.getId(), clientConnecte.getAdresse());
        historiqueCommandes.get(1).changerStatut("Validée");
        // Commande 3
        ajouterAuPanier(6, 1);
        ajouterAuPanier(7, 1);
        ajouterAuPanier(8, 2);
        passerCommande(clientConnecte.getId(), clientConnecte.getAdresse());
        historiqueCommandes.get(2).changerStatut("Validée");
        historiqueCommandes.get(2).changerStatut("Expédiée");
        // Commande 4
        ajouterAuPanier(1, 2);
        ajouterAuPanier(2, 1);
        ajouterAuPanier(3, 1);
        ajouterAuPanier(5, 2);
        passerCommande(clientConnecte.getId(), clientConnecte.getAdresse());

        historiqueCommandes.get(3).changerStatut("Validée");
        historiqueCommandes.get(3).changerStatut("Expédiée");
        historiqueCommandes.get(3).changerStatut("Livrée");

        deconnecterClient();
    }
}
