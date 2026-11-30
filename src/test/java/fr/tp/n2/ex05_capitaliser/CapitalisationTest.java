package fr.tp.n2.ex05_capitaliser;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CapitalisationTest {

    @Test
    void premiereLettreDeChaqueMotEnMajuscule() {
        assertEquals("Le Petit Prince", Capitalisation.capitaliser("le petit prince"));
    }

    @Test
    void lesAutresLettresPassentEnMinuscules() {
        assertEquals("Le Petit Prince", Capitalisation.capitaliser("LE PETIT prINCE"));
    }

    @Test
    void espacesNormalises() {
        assertEquals("Le Petit Prince", Capitalisation.capitaliser("  le   petit prince "));
    }

    @Test
    void lettresAccentuees() {
        assertEquals("Émile Zola", Capitalisation.capitaliser("émile zola"));
    }

    @Test
    void phraseVide() {
        assertEquals("", Capitalisation.capitaliser(""));
        assertEquals("", Capitalisation.capitaliser("   "));
    }
}
