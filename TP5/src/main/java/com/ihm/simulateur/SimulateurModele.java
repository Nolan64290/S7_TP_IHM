package com.ihm.simulateur;

public class SimulateurModele {
    public int calculerDureeMax(int age) {
        return (62 - age) * 12;
    }

    public double calculerCreditMax(int d_Max, double salaire) {
        return d_Max * 0.3 * salaire;
    }

    public double calculerMensualiteMax(double c_Max, int d_Max) {
        return c_Max / d_Max;
    }

    public double calculerCreditSelonDuree(int duree, double mensualiteMax) {
        return duree * mensualiteMax;
    }

    public int calculerDureeSelonMensualite(double c_Max, double mensualite) {
        return (int) Math.floor(c_Max / mensualite);
    }

    public double calculerCreditSelonMensualite(int duree, double mensualite) {
        return duree * mensualite;
    }
}