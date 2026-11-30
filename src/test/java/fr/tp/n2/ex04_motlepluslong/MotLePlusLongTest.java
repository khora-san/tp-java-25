package fr.tp.n2.ex04_motlepluslong;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MotLePlusLongTest {

    @Test
    void motLePlusLong() {
        assertEquals("programmation", MotLePlusLong.trouver("la programmation en Java"));
    }

    @Test
    void enCasDEgaliteLePremierGagne() {
        assertEquals("chat", MotLePlusLong.trouver("un chat et un rat"));
        assertEquals("abc", MotLePlusLong.trouver("abc def"));
    }

    @Test
    void espacesMultiples() {
        assertEquals("Prince", MotLePlusLong.trouver("  le   Petit   Prince  "));
    }

    @Test
    void phraseVide() {
        assertEquals("", MotLePlusLong.trouver(""));
        assertEquals("", MotLePlusLong.trouver("   "));
    }
}
