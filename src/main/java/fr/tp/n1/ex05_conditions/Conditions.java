package fr.tp.n1.ex05_conditions;

public class Conditions {

    public static double celsiusVersFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public static String mention(double note) {
        if (note < 0 || note > 20) {
            return "Note invalide";
        }
        if (note < 10) {
            return "Ajourné";
        }
        if (note < 12) {
            return "Passable";
        }
        if (note < 14) {
            return "Assez bien";
        }
        if (note < 16) {
            return "Bien";
        } else
            return "Très bien";
    }

    public static boolean estBissextile(int annee) {
        if (annee % 4 == 0 && annee % 100 != 0) {
            return true;
        }
        return annee % 400 == 0;
    }
}
