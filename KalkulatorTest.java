import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class KalkulatorTest {

    @Test
    void testujZdziesietnegoZero() {
        Assertions.assertEquals("", Kalkulator.Zdziesietnego(0, 2));
    }

    @Test
    void testujZdziesietnegoNaBinarny() {
        Assertions.assertEquals("111", Kalkulator.Zdziesietnego(7, 2));
    }

    @Test
    void testujZdziesietnegoNaSzesnastkowy() {
        Assertions.assertEquals("B22", Kalkulator.Zdziesietnego(2850, 16));
    }

    @Test
    void testujNadziesietnegoZero() {
        Assertions.assertEquals(0, Kalkulator.Nadzisietny("0", 2));
    }

    @Test
    void testujNadziesietnegoZbinarnego() {
        Assertions.assertEquals(7, Kalkulator.Nadzisietny("111", 2));
    }

    @Test
    void testujNadziesietnegoZSzesnastkowego() {
        Assertions.assertEquals(2850, Kalkulator.Nadzisietny("B22", 16));
    }
}
