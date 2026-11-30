package fr.tp.n2.ex02_palindrome;

import fr.tp.n2.ex01_inverser.Inversion;

public class Palindrome {
    // suppression espaces, ponctuation; chiffres...
    public static String queLesLettres(String texte) {
        return texte.toLowerCase().replaceAll("[^a-zA-Z]", "");
    }

    static boolean estPalindromeBis(String texte) {
        String texteInverse = Inversion.inverser(texte);
        return (queLesLettres(texte).equals(queLesLettres(texteInverse)));

    }

    static boolean estPalindrome(String texte) {
        boolean isPalindrome = true;
        texte = queLesLettres(texte);
        for (int i = 0; i < texte.length() / 2; i++) {
            if (texte.charAt(i) != texte.charAt(texte.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        return isPalindrome;
    }
}

