package fr.tp.n2.ex07_anagramme;

import java.util.Arrays;

public class Anagramme {

    static String nettoyage(String string) {
        return string.trim().toLowerCase().replaceAll("\\s", "");
    }

    public static boolean sontAnagrammes(String a, String b) {
        char[] lettresA = nettoyage(a).toCharArray();
        char[] lettresB = nettoyage(b).toCharArray();

        Arrays.sort(lettresA);
        Arrays.sort(lettresB);
        return Arrays.equals(lettresA, lettresB);
    }

    // petits tests visuels
    static void main() {
        String a = "chien", b = "niche";
        char[] lettresA = nettoyage(a).toCharArray();
        char[] lettresB = nettoyage(b).toCharArray();

        System.out.println(lettresA);
        System.out.println(lettresB);

        Arrays.sort(lettresA);
        System.out.println(lettresA);

        Arrays.sort(lettresB);
        System.out.println(lettresB);

        System.out.println(Arrays.equals(lettresA, lettresB));
    }
}
