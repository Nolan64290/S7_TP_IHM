package com.ihm.calculatrice;

public class CalculatriceModele {
    public double calculate(double nbr1, double nbr2, String ope){
        switch (ope){
            case "+":
                return nbr1+nbr2;

            case "-":
                return nbr1-nbr2;

            case "/":
                if(nbr2==0){
                    throw (new ArithmeticException("Division par zéro impossible"));
                }
                return nbr1/nbr2;

            case "*":
                return nbr1*nbr2;

            default:
                throw (new IllegalArgumentException("Opérateur non valide"));
        }
    }
}
