package fr.tp.n2.ex04_motlepluslong;

public class MotLePlusLong {
    public static String trouver(String phrase) {
        String[] mots = phrase.split(" ");
        String motLePlusLong = "";

        for (String mot : mots) {
            if (mot.length() > motLePlusLong.length()) {
                motLePlusLong = mot;
            }
        }
        return motLePlusLong;
    }
}
