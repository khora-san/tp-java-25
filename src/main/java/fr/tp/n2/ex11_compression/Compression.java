package fr.tp.n2.ex11_compression;

public class Compression {
    public static String compresser(String texte) {
        if (texte.isBlank()) return "";

        char premier = texte.charAt(0);
        int compteur = 1;
        StringBuilder resultat = new StringBuilder();

        for (int i = 1; i < texte.length(); i++) {
            // caractère similaire au précédent
            if (premier == texte.charAt(i)) {
                compteur++;
                // cas dernier caractère
                if (i == texte.length() - 1) {
                    resultat.append(texte.charAt(i)).append(compteur);
                }
                // caractère différent du précédent
            } else {
                resultat.append(premier).append(compteur);
                compteur = 1;
                premier = texte.charAt(i);
                // cas dernier caractère
                if (i == texte.length() - 1) {
                    resultat.append(texte.charAt(i)).append(compteur);
                }
            }
        }
        return resultat.toString();
    }

    static void main() {
        String t1 = "aabbccDDDDD";
        String t2 = "abaa";
        String t3 = "aab";
        System.out.println(compresser(t1));
        System.out.println(compresser(t2));
        System.out.println(compresser(t3));

    }
}
