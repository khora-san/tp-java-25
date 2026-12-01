package fr.tp.n1.ex04_fibonacci;

import java.util.Arrays;

public class Fibonacci {

    public static long terme(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n ne peut pas être négatif");
        }
        if (n == 0 || n == 1) {
            return n;
        }
        long n0 = 0, n1 = 1;
        long dernierTerme;
        for (long i = 2; i <= n; i++) {
            dernierTerme = n0 + n1;
            n0 = n1;
            n1 = dernierTerme;
        }
        return n1;
    }

    public static int termeRecursif(int n) {
        if (n == 1 || n == 0) {
            return n;
        }
        return termeRecursif(n - 1) + termeRecursif(n - 2);
    }

    public static long[] premiers(int n) {

        long[] tableau = new long[n];
        for (int i = 0; i < n; i++) {
            tableau[i] = terme(i);
        }
        return tableau;
    }

    static void main() {
        System.out.println(Arrays.toString(Fibonacci.premiers(10)));
        //[0, 1, 1, 2, 3, 5, 8, 13]
        System.out.println(terme(45));
        System.out.println(termeRecursif(45));

    }

}

