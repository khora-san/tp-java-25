package fr.tp.n1.ex03_calculs;

public class Calculs {
    public static int sommeJusqua(int n) {
        int somme = 0;
        for (int i = 1; i <= n; i++) {
            somme += i;
        }
        return somme;
    }

    public static long factorielle(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Le nombre ne peut pas être négatif !");
        }

        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static boolean estPremier(int n) {
        if (n <= 1)
            return false;

        for (int i = 2; i < n; i++)
            if (n % i == 0)
                return false;

        return true;
    }

    static void main() {
        System.out.println("Long.MAX_VALUE   = " + Long.MAX_VALUE);
        System.out.println("Factorielle 21  = " +factorielle(21));
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);
        System.out.println("Factorielle 13    = " +factorielle(13));
    }
}
