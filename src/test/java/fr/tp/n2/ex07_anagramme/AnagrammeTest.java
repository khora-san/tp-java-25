package fr.tp.n2.ex07_anagramme;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnagrammeTest {

    @Test
    void anagrammes() {
        assertTrue(Anagramme.sontAnagrammes("chien", "niche"));
        assertTrue(Anagramme.sontAnagrammes("Marie", "aimer"));
    }

    @Test
    void lesEspacesSontIgnores() {
        assertTrue(Anagramme.sontAnagrammes("la crise", "ecrisla"));
    }

    @Test
    void pasDesAnagrammes() {
        assertFalse(Anagramme.sontAnagrammes("java", "jaava"));
        assertFalse(Anagramme.sontAnagrammes("livre", "libre"));
    }

    @Test
    void unMotEstSonPropreAnagramme() {
        assertTrue(Anagramme.sontAnagrammes("sql", "sql"));
    }
}
