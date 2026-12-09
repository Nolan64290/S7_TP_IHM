package com.ihm.librairie.modeles;

public class Livre {
    private int id;
    private String titre;
    private String auteur;
    private String editeur;
    private double prix;
    private int stock;
    private String resume;
    private int anneeEdition;
    private String genre;

    public Livre(int id, String titre, String auteur, String editeur, double prix, int stock, String resume, int anneeEdition, String genre) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.editeur = editeur;
        this.prix = prix;
        this.stock = stock;
        this.resume = resume;
        this.anneeEdition = anneeEdition;
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public String getEditeur() {
        return editeur;
    }

    public double getPrix() {
        return prix;
    }

    public int getStock() {
        return stock;
    }

    public String getResume() {
        return resume;
    }

    public int getAnneeEdition() {
        return anneeEdition;
    }

    public String getGenre() {
        return genre;
    }

    public boolean estDisponible() {
        return stock > 0;
    }

    public void diminuerStock(int quantite) {
        if (quantite <= 0 || quantite > stock) {
            throw new IllegalArgumentException("La quantité demandée dépasse le stock disponible.");
        }
        stock -= quantite;
    }

    public void augmenterStock(int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }
        stock += quantite;
    }

    @Override
    public String toString() {
        String disponibilite = "Rupture de stock";
        if (estDisponible()) {
            disponibilite = stock + " exemplaire(s) disponible(s)";
        }
        return titre + " - " + auteur + " - "
            + String.format(java.util.Locale.FRANCE, "%.2f €", prix) + " - " + disponibilite;
    }
}
