package com.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class KontoTest {

    private static final double DELTA = 0.0001;
    private Konto konto;

    @Before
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

    @Test(expected = IllegalArgumentException.class)
    public void einzahlenUeber10000IstUngueltig() {
        konto.einzahlen(10000.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void einzahlen0IstUngueltig() {
        konto.einzahlen(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void einzahlenNegativIstUngueltig() {
        konto.einzahlen(-50);
    }
}