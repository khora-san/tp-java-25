package fr.tp.n1.ex02_fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public static String valeur(int i) {

        // divisible par 3 et par 5.
        if (i % 3 == 0 && i % 5 == 0) {
            return "FizzBuzz";
        }
        // divisible par 3.
        else if (i % 3 == 0) {
            return "Fizz";
        }
        // divisible par 5.
        else if (i % 5 == 0) {
            return "Buzz";
        }
        // ni multiple de 3 ni de 5, affiché en texte
        else
            return String.valueOf(i);
    }

    public static List<String> jusqua(int n) {
        List<String> resultat = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            resultat.add(valeur(i));
        }
        return resultat;
    }
}