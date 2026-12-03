package com.example;

public class Konto {

    private double kontostand = 0;

    public void einzahlen(double betrag) {
        if (betrag <= 0 || betrag > 10000) {
            throw new IllegalArgumentException("Ungültiger Betrag");
        }
        kontostand += betrag;
    }

    public void abheben(double betrag) {
        if (betrag <= 0) {
            throw new IllegalArgumentException("Ungültiger Betrag");
        }
        if (betrag > kontostand) {
            throw new IllegalStateException("Nicht genug Guthaben");
        }
        kontostand -= betrag;
    }

    public double getKontostand() {
        if (kontostand >= 0) {
            return kontostand;
        }
        return kontostand;
    }
}