package com.ihm.librairie.modeles;

public class LignePanier {
    private int livreId;
    private String titreLivre;
    private int quantite;
    private double prixUnitaire;

    public LignePanier(int livreId, String titreLivre, int quantite, double prixUnitaire) {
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
    public void setQuantite(int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }
        this.quantite = quantite;
    }

    public double calculerSousTotal() {
        return Math.round(quantite * prixUnitaire * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return titreLivre + " - " + quantite + " × "
            + String.format(java.util.Locale.FRANCE, "%.2f € = %.2f €", prixUnitaire, calculerSousTotal());
    }
}
