package com.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;

public class BestellungTest {

    @Test
    public void berechneGesamtpreisTest() {

        PreisService mock = Mockito.mock(PreisService.class);

        Mockito.when(mock.getPreis()).thenReturn(10.0);

        Bestellung bestellung = new Bestellung(mock);

        assertEquals(30.0, bestellung.berechneGesamtpreis(3));
    }

    @Test
    public void berechneGesamtpreisBeiNullTest() {

        PreisService mock = Mockito.mock(PreisService.class);

        Mockito.when(mock.getPreis()).thenReturn(50.0);

        Bestellung bestellung = new Bestellung(mock);

        assertEquals(0.0, bestellung.berechneGesamtpreis(0));
    }
}