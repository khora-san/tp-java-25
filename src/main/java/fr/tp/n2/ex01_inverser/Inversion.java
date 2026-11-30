package fr.tp.n2.ex01_inverser;

public class Inversion {

    // avec une boucle
    public static String inverser(String texte) {
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < texte.length(); i++) {
            output.insert(0, texte.charAt(i));
        }
        return output.toString();
    }

    // avec StringBuilder
    public static String inverserAvecStringBuilder(String texte) {
        StringBuilder sb = new StringBuilder(texte).reverse();
        return sb.toString();
    }

    static void main() {
        System.out.println(inverser("?avaJ"));
        System.out.println(inverserAvecStringBuilder("ruojnoB"));
    }
}
