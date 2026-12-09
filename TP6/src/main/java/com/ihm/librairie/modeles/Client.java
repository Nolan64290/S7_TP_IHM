package com.ihm.librairie.modeles;

import com.ihm.librairie.GestionnaireApplication;

import java.util.ArrayList;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String telephone;
    private String adresse;
    private boolean connecte;
    private ArrayList<LignePanier> panierSauvegarde = new ArrayList<>();

    public Client(int id, String nom, String prenom, String email, String password, String telephone, String adresse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.password = password;
        this.telephone = telephone;
        this.adresse = adresse;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public boolean seConnecter() {
        connecte = !email.isBlank() && !password.isBlank();
        return connecte;
    }

    public void seDeconnecter() {
        connecte = false;
    }

    public boolean estConnecte() {
        return connecte;
    }

    public void modifierProfil() {
        nom = nom.strip();
        prenom = prenom.strip();
        adresse = adresse.strip();
        telephone = telephone.strip();
    }

    public void modifierProfil(String nom, String prenom, String adresse, String telephone) {
        GestionnaireApplication.verifierProfil(nom, prenom, adresse, telephone);
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        modifierProfil();
    }

    public ArrayList<LignePanier> getPanierSauvegarde() {
        return panierSauvegarde;
    }
}
