package fr.tp.n3;

import org.junit.jupiter.api.Test;

import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class LivreTest {

    @Test
    void titreVideRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Livre("", "bidule", 10, 0, "1234567890123"));
    }

    @Test
    void prixNegatifRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Livre("titre", "bidule", -10, 0, "1234567890123"));
    }

    @Test
    void stockNegatifRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Livre("titre", "bidule", 10, -20, "1234567890123"));
    }

    @Test
    void IsbnNonConformeRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Livre("titre", "bidule", 10, 0, "123456789012"));
    }

    @Test
    void IsbnNullRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Livre("titre", "bidule", 10, 0, null));
    }

    @Test
    void modifierPrixNegatifRefuse() {
        Livre livre1 = new Livre("La Procrastination Pour les Nuls", "Jeremie Fandos", 25, 0, "1234567890123");
        assertThrows(IllegalArgumentException.class, () -> livre1.setPrix(-99));

    }

    @Test
    void toStringFormateCorrectement() {
        Livre livre1 = new Livre("Titre-du-livre", "Prénom Nom", 49.9, 0, "1234567890123");
        assertEquals("""
                Titre-du-livre (Prénom Nom) - 49,90 €""", livre1.toString());
    }

    @Test
    void equalsSeBaseUniquementSurLIsbn() {
        Livre livre1 = new Livre("La Procrastination Pour les Nuls", "Jeremie Fandos", 25, 0, "1234567890123");
        Livre livre2 = new Livre("La Procrastination Pour les Nuls - v2", "J. Fandos", 35, 100, "1234567890123");
        Livre livre3 = new Livre("La Procrastination Pour les Nuls", "Jeremie Fandos", 25, 0, "1234567890124");
        assertEquals(livre1, livre2);
        assertNotEquals(livre1, livre3);
    }

    @Test
    void unHashsetNeGardeQunExemplaireAvecMemeIsbn() {
        HashSet<Livre> hs = new HashSet<>();
        hs.add(new Livre("La Procrastination Pour les Nuls", "Jeremie Fandos", 25, 0, "1234567890123"));
        hs.add(new Livre("La Procrastination Pour les Nuls - v2", "J. Fandos", 35, 100, "1234567890123"));
        assertEquals(1, hs.size());
    }

}
