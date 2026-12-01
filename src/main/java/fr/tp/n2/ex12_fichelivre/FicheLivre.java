package fr.tp.n2.ex12_fichelivre;

import java.text.NumberFormat;
import java.util.Locale;

public class FicheLivre {
    public static String fiche(String titre, String auteur, double prix) {

        String prixFormate = String.format("%.2f", prix);

        StringBuilder bloc = new StringBuilder();
        bloc.append("Titre  : ").append(titre).append("\n")
                .append("Auteur : ").append(auteur).append("\n")
                .append("Prix   : ").append(prixFormate).append(" €");
        return bloc.toString();
    }

    static void main() {
        String titre = "Dune";
        String auteur = "Frank Herbert";
        double prix = 9.999;

        System.out.println(fiche(titre, auteur, prix));

        String prixFormate = String.format("%.2f", prix);
        System.out.println(prixFormate);

    }
}
