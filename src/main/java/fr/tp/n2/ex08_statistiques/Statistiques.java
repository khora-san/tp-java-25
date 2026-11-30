package fr.tp.n2.ex08_statistiques;

public class Statistiques {

    public static int max(int[] valeurs) {
        if (valeurs == null || valeurs.length == 0) {
            throw new IllegalArgumentException("Tableau vide ou null");
        }

        int max = Integer.MIN_VALUE;
        for (int valeur : valeurs) {
            if (valeur > max) {
                max = valeur;
            }
        }
        return max;

    }


    public static int min(int[] valeurs) {
        if (valeurs == null || valeurs.length == 0) {
            throw new IllegalArgumentException("Tableau vide ou null");
        }

        int min = Integer.MAX_VALUE;
        for (int valeur : valeurs) {
            if (valeur < min) {
                min = valeur;
            }
        }
        return min;
    }

    public static double moyenne(int[] valeurs) {
        if (valeurs == null || valeurs.length == 0) {
            throw new IllegalArgumentException("Tableau vide ou null");
        }

        double somme = 0;
        for (int valeur : valeurs) {
            somme += valeur;
        }
        return somme / (valeurs.length);
    }
}

