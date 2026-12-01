package fr.tp.n2.ex12_fichelivre;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FicheLivreTest {

    @Test
    void ficheFormatee() {
        String attendu = """
                Titre  : Dune
                Auteur : Frank Herbert
                Prix   : 12,50 €""";
        assertEquals(attendu, FicheLivre.fiche("Dune", "Frank Herbert", 12.5));
    }

    @Test
    void prixArrondiADeuxDecimales() {
        assertTrue(FicheLivre.fiche("1984", "George Orwell", 9.999).endsWith("Prix   : 10,00 €"));
    }
}
