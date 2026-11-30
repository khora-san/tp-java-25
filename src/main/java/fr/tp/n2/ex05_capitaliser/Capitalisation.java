package fr.tp.n2.ex05_capitaliser;

import java.util.Locale;

public class Capitalisation {
    static String capitaliser(String phrase) {
        try {

            String[] mots = phrase.trim().toLowerCase().split("\\s+");
            StringBuilder sb = new StringBuilder();
            for (String mot : mots) {
                mot = mot.substring(0, 1).toUpperCase() + mot.substring(1);
                sb.append(mot).append(" ");
            }
            return sb.substring(0, sb.length() - 1);

        } catch (StringIndexOutOfBoundsException e) {
            return "";
        }

    }

    static void main() {
        String[] mots = " Une  phrase   avec espaces ".trim().toLowerCase().split("\\s+");
        System.out.println(mots[1]);
    }
}
