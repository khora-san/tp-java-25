package fr.tp.n3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuteurTest {

    @Test
    void NomNonConformeRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Auteur("", null, "France"));
        assertThrows(IllegalArgumentException.class, () -> new Auteur("", "", "France"));
    }

    @Test
    void PrenomBlankDevientNull() {
        Auteur auteur = new Auteur("", "Bordage", "France");
        assertNull(auteur.prenom());
    }

    @Test
    void nomCompletAnonymiseQuandPrenomAbsent() {
        Auteur auteur = new Auteur("", "Bordage", "France");
        assertEquals("Anonyme", auteur.nomComplet());

    }

    @Test
    void equalsEstCorrectementGeneree() {
        Auteur auteur1 = new Auteur("", "Bordage", "France");
        Auteur auteur2 = new Auteur("", "Bordage", "France");
        assertEquals(auteur1, auteur2);
    }

    @Test
    public void givenNomPrenomEtPaysValides_whenGet_thenValeursCorrectesRetournees() {
        String prenom = "Pierre";
        String nom = "Bordage";
        String pays = "France";

        Auteur auteur = new Auteur(prenom, nom, pays);

        assertEquals(prenom, auteur.prenom());
        assertEquals(nom, auteur.nom());
        assertEquals(pays, auteur.pays());

    }
}
