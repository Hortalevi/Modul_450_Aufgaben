package com.example;

/**
 * Hello world!
 */

public class Exam {

    public static double note(int erzieltePunktzahl, int moeglichePunktzahl) {
        if (moeglichePunktzahl <= 0) {
            throw new IllegalArgumentException("Mögliche Punktzahl muss grösser als 0 sein.");
        }
        if (erzieltePunktzahl < 0) {
            throw new IllegalArgumentException("Erzielte Punktzahl darf nicht negativ sein.");
        }
        if (erzieltePunktzahl > moeglichePunktzahl) {
            throw new IllegalArgumentException("Erzielte Punktzahl darf nicht grösser als die mögliche sein.");
        }
        double note = (double) erzieltePunktzahl / moeglichePunktzahl * 5 + 1;
        return Math.round(note * 10) / 10.0;
    }
}
