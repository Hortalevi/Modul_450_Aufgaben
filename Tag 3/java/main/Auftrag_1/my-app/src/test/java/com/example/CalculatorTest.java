package com.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    @Test
    public void addTest(){
        int resultat = Calculator.add(5, 5);
        assertEquals(10, resultat);
    }

    @Test
    public void adds_two_floats(){
        float result = Calculator.add_two_numbers(0.5, 0.7);
        assertEquals(1.2, result);
    }
}