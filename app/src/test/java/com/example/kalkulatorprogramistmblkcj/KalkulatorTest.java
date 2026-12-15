package com.example.kalkulatorprogramistmblkcj;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class KalkulatorTest {
    @Test
    public void testujZdziesietnegoZero() {
        assertEquals("", Kalkulator.Zdziesietnego(0, 2));
    }

    @Test
    public void testujZdziesietnegoNaBinarny() {
        assertEquals("111", Kalkulator.Zdziesietnego(7, 2));
    }

    @Test
    public void testujZdziesietnegoNaSzesnastkowy() {
       assertEquals("B22", Kalkulator.Zdziesietnego(2850, 16));
    }

    @Test
    public void testujNadziesietnegoZero() {
        assertEquals(0, Kalkulator.Nadzisietny("0", 2));
    }

    @Test
    public void testujNadziesietnegoZbinarnego() {
        assertEquals(7, Kalkulator.Nadzisietny("111", 2));
    }

    @Test
    public void testujNadziesietnegoZSzesnastkowego() {
        assertEquals(2850, Kalkulator.Nadzisietny("B22", 16));
    }
}