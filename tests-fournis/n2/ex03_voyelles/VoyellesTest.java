package fr.tp.n2.ex03_voyelles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VoyellesTest {

    @Test
    void compterLesVoyelles() {
        assertEquals(3, Voyelles.compter("Bonjour"));
        assertEquals(2, Voyelles.compter("Java 25"));
        assertEquals(6, Voyelles.compter("AEIOUY"));
    }

    @Test
    void aucuneVoyelle() {
        assertEquals(0, Voyelles.compter("brrr"));
        assertEquals(0, Voyelles.compter(""));
    }

    @Test
    void textNullDonneZero() {
        assertEquals(0, Voyelles.compter(null));
    }
}
