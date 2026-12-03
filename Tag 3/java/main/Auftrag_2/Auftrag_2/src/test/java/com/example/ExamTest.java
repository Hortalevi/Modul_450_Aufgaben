package com.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Unit test for simple App.
 */
public class ExamTest {
    /**
     * Rigorous Test :-)
     */

    private static final float DELTA = 0.0001f;

    @Test
    public void vollePunktzahlErgibtNote6() {
        assertEquals(6.0f, Exam.note((byte) 20, (byte) 20), DELTA);
    }

    @Test
    public void nullPunkteErgibtNote1() {
        assertEquals(1.0f, Exam.note((byte) 0, (byte) 20), DELTA);
    }

    @Test
    public void halbePunktzahlErgibtNote3Komma5() {
        assertEquals(3.5f, Exam.note((byte) 10, (byte) 20), DELTA);
    }

    @Test
    public void siebenVonZehnErgibtNote4Komma5() {
        assertEquals(4.5f, Exam.note((byte) 7, (byte) 10), DELTA);
    }

    @Test
    public void noteWirdAufZehntelGerundet() {
        assertEquals(4.3f, Exam.note((byte) 2, (byte) 3), DELTA);
    }
}
