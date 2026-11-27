package fr.tp.n2.ex08_statistiques;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatistiquesTest {

    private final int[] valeurs = {12, -4, 7, 25, 0};

    @Test
    void maximum() {
        assertEquals(25, Statistiques.max(valeurs));
        assertEquals(-1, Statistiques.max(new int[]{-3, -1, -8}));
    }

    @Test
    void minimum() {
        assertEquals(-4, Statistiques.min(valeurs));
    }

    @Test
    void moyenne() {
        assertEquals(8.0, Statistiques.moyenne(valeurs), 0.0001);
        assertEquals(2.5, Statistiques.moyenne(new int[]{2, 3}), 0.0001);
    }

    @Test
    void moyenneSansDepassement() {
        int[] grands = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        assertEquals(Integer.MAX_VALUE, Statistiques.moyenne(grands), 0.0001);
    }

    @Test
    void tableauVideOuNullRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Statistiques.max(new int[]{}));
        assertThrows(IllegalArgumentException.class, () -> Statistiques.min(null));
        assertThrows(IllegalArgumentException.class, () -> Statistiques.moyenne(new int[]{}));
    }
}
