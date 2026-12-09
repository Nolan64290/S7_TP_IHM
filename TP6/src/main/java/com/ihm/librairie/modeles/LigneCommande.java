package com.ihm.librairie.modeles;

public class LigneCommande {
    private int livreId;
    private String titreLivre;
    private int quantite;
    private double prixUnitaire;

    public LigneCommande(int livreId, String titreLivre, int quantite, double prixUnitaire) {
        this.livreId = livreId;
        this.titreLivre = titreLivre;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public int getLivreId() {
        return livreId;
    }

    public String getTitreLivre() {
        return titreLivre;
    }

    public int getQuantite() {
        return quantite;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }
    public double getSousTotal() {
        return Math.round(quantite * prixUnitaire * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return titreLivre + " - " + quantite + " × " + String.format(java.util.Locale.FRANCE, "%.2f € = %.2f €", prixUnitaire, getSousTotal());
    }
}
