package fr.tp.n2.ex10_dichotomie;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DichotomieTest {

    private final int[] trie = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

    @Test
    void valeurPresente() {
        assertEquals(5, Dichotomie.rechercher(trie, 23));
        assertEquals(0, Dichotomie.rechercher(trie, 2));
        assertEquals(9, Dichotomie.rechercher(trie, 91));
    }

    @Test
    void valeurAbsente() {
        assertEquals(-1, Dichotomie.rechercher(trie, 1));
        assertEquals(-1, Dichotomie.rechercher(trie, 13));
        assertEquals(-1, Dichotomie.rechercher(trie, 100));
    }

    @Test
    void tableauVide() {
        assertEquals(-1, Dichotomie.rechercher(new int[]{}, 4));
    }
}
