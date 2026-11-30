package fr.tp.n1.ex05_conditions;

import fr.tp.n1.ex05_conditions.Conditions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConditionsTest {

    @Test
    void conversionDeTemperature() {
        assertEquals(32.0, Conditions.celsiusVersFahrenheit(0), 0.001);
        assertEquals(212.0, Conditions.celsiusVersFahrenheit(100), 0.001);
        assertEquals(-40.0, Conditions.celsiusVersFahrenheit(-40), 0.001);
        assertEquals(98.6, Conditions.celsiusVersFahrenheit(37), 0.001);
    }

    @Test
    void mentions() {
        assertEquals("Ajourné", Conditions.mention(0));
        assertEquals("Ajourné", Conditions.mention(9.99));
        assertEquals("Passable", Conditions.mention(10));
        assertEquals("Assez bien", Conditions.mention(12));
        assertEquals("Bien", Conditions.mention(14.5));
        assertEquals("Très bien", Conditions.mention(16));
        assertEquals("Très bien", Conditions.mention(20));
    }

    @Test
    void noteInvalide() {
        assertEquals("Note invalide", Conditions.mention(-1));
        assertEquals("Note invalide", Conditions.mention(20.5));
    }

    @Test
    void anneesBissextiles() {
        assertTrue(Conditions.estBissextile(2024));
        assertTrue(Conditions.estBissextile(2000));
        assertFalse(Conditions.estBissextile(2026));
        assertFalse(Conditions.estBissextile(1900));
    }
}
