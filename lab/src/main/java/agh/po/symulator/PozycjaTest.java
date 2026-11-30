package main.java.agh.po.symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PozycjaTest {
    @Test
    void testPrzemiescKrokPosredni() {
        Pozycja pozycja = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);


        pozycja.przemiesc(1.0, 2.5, cel);

        assertEquals(1.5, pozycja.getX(), 0.001);
        assertEquals(2.0, pozycja.getY(), 0.001);
    }
}