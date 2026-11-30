package fr.tp.n1.ex07_mystere;

import fr.tp.n1.ex07_mystere.NombreMystere;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NombreMystereTest {

    @Test
    void propositionTropPetite() {
        assertEquals("C'est plus", NombreMystere.comparer(42, 10));
    }

    @Test
    void propositionTropGrande() {
        assertEquals("C'est moins", NombreMystere.comparer(42, 99));
    }

    @Test
    void bonneProposition() {
        assertEquals("Gagné", NombreMystere.comparer(42, 42));
    }
}
