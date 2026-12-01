package fr.tp.n2.ex09_tri;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TriABullesTest {

    @Test
    void trierUnTableau() {
        int[] t = {5, 3, 8, 1, 9, 2};
        TriABulles.trier(t);
        assertArrayEquals(new int[]{1, 2, 3, 5, 8, 9}, t);
    }

    @Test
    void avecDoublonsEtNegatifs() {
        int[] t = {3, -1, 3, 0, -1};
        TriABulles.trier(t);
        assertArrayEquals(new int[]{-1, -1, 0, 3, 3}, t);
    }

    @Test
    void tableauDejaTrieOuVide() {
        int[] trie = {1, 2, 3};
        TriABulles.trier(trie);
        assertArrayEquals(new int[]{1, 2, 3}, trie);
        int[] vide = {};
        TriABulles.trier(vide);
        assertArrayEquals(new int[]{}, vide);
    }
}
