package fr.tp.n2.ex06_cesar;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CesarTest {

    @Test
    void chiffrementSimple() {
        assertEquals("def", Cesar.chiffrer("abc", 3));
        assertEquals("Ehoorq", Cesar.chiffrer("Bellon", 3));
    }

    @Test
    void retourAuDebutDeLAlphabet() {
        assertEquals("abc", Cesar.chiffrer("xyz", 3));
        assertEquals("ABC", Cesar.chiffrer("XYZ", 3));
    }

    @Test
    void lesAutresCaracteresSontConserves() {
        assertEquals("Mdyd 25 !", Cesar.chiffrer("Java 25 !", 3));
    }

    @Test
    void decalageNegatifOuSuperieurA26() {
        assertEquals("xyz", Cesar.chiffrer("abc", -3));
        assertEquals("def", Cesar.chiffrer("abc", 29));
    }

    @Test
    void dechiffrerAnnuleChiffrer() {
        String message = "Rendez-vous a la librairie a 14h";
        assertEquals(message, Cesar.dechiffrer(Cesar.chiffrer(message, 11), 11));
    }
}
