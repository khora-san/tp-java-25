package fr.tp.n1.ex03_calculs;

import fr.tp.n1.ex03_calculs.Calculs;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculsTest {

    @Test
    void somme() {
        assertEquals(1, Calculs.sommeJusqua(1));
        assertEquals(55, Calculs.sommeJusqua(10));
        assertEquals(5050, Calculs.sommeJusqua(100));
    }

    @Test
    void sommeVautZeroPourUnNombreInferieurA1() {
        assertEquals(0, Calculs.sommeJusqua(0));
        assertEquals(0, Calculs.sommeJusqua(-5));
    }

    @Test
    void factorielle() {
        assertEquals(1, Calculs.factorielle(0));
        assertEquals(1, Calculs.factorielle(1));
        assertEquals(120, Calculs.factorielle(5));
        assertEquals(2_432_902_008_176_640_000L, Calculs.factorielle(20));
    }

    @Test
    void factorielleRefuseUnNombreNegatif() {
        assertThrows(IllegalArgumentException.class, () -> Calculs.factorielle(-1));
    }

    @Test
    void nombresPremiers() {
        assertTrue(Calculs.estPremier(2));
        assertTrue(Calculs.estPremier(3));
        assertTrue(Calculs.estPremier(97));
        assertTrue(Calculs.estPremier(7919));
    }

    @Test
    void nombresNonPremiers() {
        assertFalse(Calculs.estPremier(-7));
        assertFalse(Calculs.estPremier(0));
        assertFalse(Calculs.estPremier(1));
        assertFalse(Calculs.estPremier(4));
        assertFalse(Calculs.estPremier(91));
    }
}
