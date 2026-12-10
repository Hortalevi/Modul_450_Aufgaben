package com.example;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.*;

public class KontoTest {

    private static final double DELTA = 0.0001;
    private Konto konto;

    @BeforeEach
    public void setUp() {
        konto = new Konto();
    }

    @Test
    public void neuesKontoStartetBei0() {
        assertEquals(0.0, konto.getKontostand(), DELTA);
    }

    @Test
    public void einzahlenErhoehtKontostand() {
        konto.einzahlen(100);
        assertEquals(100.0, konto.getKontostand(), DELTA);
    }

    @Test
    public void einzahlenGenau10000IstErlaubt() {
        konto.einzahlen(10000);
        assertEquals(10000.0, konto.getKontostand(), DELTA);
    }

    @Test
    public void einzahlenUeber10000IstUngueltig() {
        assertThrows(IllegalArgumentException.class, () -> {
            konto.einzahlen(10000.01);
        });
    }

    @Test
    public void einzahlen0IstUngueltig() {
        assertThrows(IllegalArgumentException.class, () -> {
            konto.einzahlen(0);
        });
    }

    @Test
    public void einzahlenNegativIstUngueltig() {
        assertThrows(IllegalArgumentException.class, () -> {
            konto.einzahlen(-50);
        });
    }

    @Test
    public void abhebenVerringertKontostand() throws Exception {
        konto.einzahlen(100);
        konto.abheben(30);
        assertEquals(70.0, konto.getKontostand(), DELTA);
    }

    @Test
    public void abhebenMitRappen() throws Exception {
        konto.einzahlen(100);
        konto.abheben(0.5);
        assertEquals(99.5, konto.getKontostand(), DELTA);
    }

    @Test
    public void ganzenKontostandAbheben() throws Exception {
        konto.einzahlen(100);
        konto.abheben(100);
        assertEquals(0.0, konto.getKontostand(), DELTA);
    }

    @Test
    public void abhebenMehrAlsKontostandIstUngueltig() {
        konto.einzahlen(100);
        assertThrows(IllegalStateException.class, () -> {
            konto.abheben(150);
        });
    }

    @Test
    public void abheben0IstUngueltig() {
        assertThrows(IllegalArgumentException.class, () -> {
            konto.abheben(0);
        });
    }

    @Test
    public void abhebenNegativIstUngueltig() {
        assertThrows(IllegalArgumentException.class, () -> {
            konto.abheben(-20);
        });
    }
}