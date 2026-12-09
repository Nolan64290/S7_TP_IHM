package com.ihm.librairie.modeles;

import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class Commande {
    private int id;
    private int clientId;
    private Date dateCommande;
    private double total;
    private ArrayList<LigneCommande> lignesCommande = new ArrayList<>();
    private String statut = "En attente";
    private String adresseLivraison;
    private double fraisLivraison;

    public Commande(int id, int clientId, String adresseLivraison, double fraisLivraison) {
        this.id = id;
        this.clientId = clientId;
        this.adresseLivraison = adresseLivraison;
        this.fraisLivraison = fraisLivraison;
        dateCommande = new Date();
    }

    public void ajouterLigne(LigneCommande ligne) {
        lignesCommande.add(ligne);
        calculerTotal();
    }

    public void calculerTotal() {
        total = fraisLivraison;
        for (LigneCommande ligne : lignesCommande) {
            total += ligne.getSousTotal();
        }
        total = Math.round(total * 100.0) / 100.0;
    }

    public int getId() {
        return id;
    }
    public int getClientId() {
        return clientId;
    }
    public Date getDateCommande() {
        return new Date(dateCommande.getTime());
    }
    public double getTotal() {
        return total;
    }
    public String getStatut() {
        return statut;
    }
    public String getAdresseLivraison() {
        return adresseLivraison;
    }
    public double getFraisLivraison() {
        return fraisLivraison;
    }
    public ArrayList<LigneCommande> getLignesCommande() {
        return new ArrayList<>(lignesCommande);
    }

    public boolean estAnnulable() {
        return statut.equals("En attente") || statut.equals("Validée");
    }

    public void changerStatut(String nouveauStatut) {
        boolean autorise = statut.equals("En attente") && nouveauStatut.equals("Validée")
            || statut.equals("Validée") && nouveauStatut.equals("Expédiée")
            || statut.equals("Expédiée") && nouveauStatut.equals("Livrée")
            || estAnnulable() && nouveauStatut.equals("Annulée");
        if (!autorise) {
            throw new IllegalArgumentException("Ce changement de statut est impossible.");
        }
        statut = nouveauStatut;
    }

    @Override
    public String toString() {
        return "Commande n°" + id + " - " + new SimpleDateFormat("dd/MM/yyyy").format(dateCommande)
            + " - " + statut + " - " + String.format(Locale.FRANCE, "%.2f €", total);
    }
}
