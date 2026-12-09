package com.ihm.convertisseur;

public class ConvertisseurModele {
    public double convertirDevise(double valeur) {
        return valeur / 0.92;
    }
    public double convertirDeviseInv(double valeur){
        return valeur * 0.92;
    }

    public double convertirMesure(double valeur) {
        return valeur * 0.9144;
    }
    public double convertirMesureInv(double valeur){
        return valeur / 0.9144;
    }

    public double convertirTemperature(double valeur) {
        return (valeur - 32) * 5.0 / 9.0;
    }
    public double convertirTemperatureInv(double valeur){
        return valeur * 0.9 / 5.0 + 32;
    }
}