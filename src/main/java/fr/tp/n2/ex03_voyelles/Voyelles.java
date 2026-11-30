package fr.tp.n2.ex03_voyelles;

public class Voyelles {

    public static int compter(String texte) {
        if (texte == null) return 0;
        int compteur = 0;
        for (int i = 0; i < texte.length(); i++) {
            if (texte.toLowerCase().substring(i, i + 1).matches("[aeiouy]")) {
                compteur++;
            }
        }
        return compteur;
    }
}
