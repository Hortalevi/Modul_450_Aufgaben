package com.example;

public class Bestellung {

    private final PreisService preisService;

    public Bestellung(PreisService preisService) {
        this.preisService = preisService;
    }

    public double berechneGesamtpreis(int anzahl) {
        return preisService.getPreis() * anzahl;
    }
}