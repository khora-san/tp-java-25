package fr.tp.n2.ex02_palindrome;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeTest {

    @Test
    void motsPalindromes() {
        assertTrue(Palindrome.estPalindrome("kayak"));
        assertTrue(Palindrome.estPalindrome("Radar"));
    }

    @Test
    void phrasesPalindromesEnIgnorantEspacesEtPonctuation() {
        assertTrue(Palindrome.estPalindrome("Engage le jeu que je le gagne"));
        assertTrue(Palindrome.estPalindrome("A man, a plan, a canal: Panama!"));
    }

    @Test
    void nonPalindromes() {
        assertFalse(Palindrome.estPalindrome("java"));
        assertFalse(Palindrome.estPalindrome("Bonjour"));
    }

    @Test
    void chaineVideOuUnCaractere() {
        assertTrue(Palindrome.estPalindrome(""));
        assertTrue(Palindrome.estPalindrome("x"));
    }
}
