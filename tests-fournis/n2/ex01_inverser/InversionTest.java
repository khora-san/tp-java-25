package fr.tp.n2.ex01_inverser;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InversionTest {

    @Test
    void inverserUnMot() {
        assertEquals("avaj", Inversion.inverser("java"));
        assertEquals("ruojnoB", Inversion.inverser("Bonjour"));
    }

    @Test
    void casLimites() {
        assertEquals("", Inversion.inverser(""));
        assertEquals("a", Inversion.inverser("a"));
    }

    @Test
    void lesDeuxVersionsDonnentLeMemeResultat() {
        String texte = "Le Petit Prince";
        assertEquals(Inversion.inverser(texte), Inversion.inverserAvecStringBuilder(texte));
    }
}
