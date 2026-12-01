package fr.tp.n2.ex10_dichotomie;

public class Dichotomie {
    public static int rechercher(int[] trie, int valeur) {
        int debut = 0;
        int fin = trie.length - 1;

        while (debut <= fin) {
            int milieu = debut + (fin - debut) / 2;

            // la valeur est-elle au milieu ?
            if (trie[milieu] == valeur)
                return milieu;

            // la valeur est-elle à droite ?
            if (trie[milieu] < valeur)
                debut = milieu + 1;

            // sinon, on cherche à gauche
            else
                fin = milieu - 1;
        }
        // si la valeur n'est pas présente dans le tableau
        return -1;
    }
}

