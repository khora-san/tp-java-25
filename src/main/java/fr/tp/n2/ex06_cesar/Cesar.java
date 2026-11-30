package fr.tp.n2.ex06_cesar;

public class Cesar {

    public static String chiffrer(String texte, int decalage) {
        StringBuilder resultat = new StringBuilder();
        for (int i = 0; i < texte.length(); i++) {
            if (decalage >= 0) {
                if (Character.isLowerCase(texte.charAt(i))) {
                    resultat.append((char) ('a' + ((texte.charAt(i) - 'a' + decalage) % 26)));
                } else if (Character.isUpperCase(texte.charAt(i))) {
                    resultat.append((char) ('A' + ((texte.charAt(i) - 'A' + decalage) % 26)));
                } else {
                    resultat.append(texte.charAt(i));
                }
            } else {
                if (Character.isLowerCase(texte.charAt(i))) {
                    resultat.append((char) ('a' + (26 + texte.charAt(i) - 'a' + decalage % 26) % 26));
                } else if (Character.isUpperCase(texte.charAt(i))) {
                    resultat.append((char) ('A' + (26 + texte.charAt(i) - 'A' + decalage % 26) % 26));
                } else {
                    resultat.append(texte.charAt(i));
                }
            }
        }
        return resultat.toString();
    }

    public static String dechiffrer(String texte, int decalage) {
        StringBuilder resultat = new StringBuilder();
        for (int i = 0; i < texte.length(); i++) {
            if (decalage >= 0) {
                if (Character.isLowerCase(texte.charAt(i))) {
                    resultat.append((char) ('a' + (26 + texte.charAt(i) - 'a' - decalage % 26) % 26));
                } else if (Character.isUpperCase(texte.charAt(i))) {
                    resultat.append((char) ('A' + (26 + texte.charAt(i) - 'A' - decalage % 26) % 26));
                } else {
                    resultat.append(texte.charAt(i));
                }
            } else {
                if (Character.isLowerCase(texte.charAt(i))) {
                    resultat.append((char) ('a' + ((texte.charAt(i) - 'a' - decalage) % 26)));
                } else if (Character.isUpperCase(texte.charAt(i))) {
                    resultat.append((char) ('A' + ((texte.charAt(i) - 'A' - decalage) % 26)));
                } else {
                    resultat.append(texte.charAt(i));
                }
            }
        }
        return resultat.toString();
    }

    static void main() {
        System.out.println(chiffrer("ABC", -3));
        System.out.println(chiffrer("xyz", 3));

    }
}
