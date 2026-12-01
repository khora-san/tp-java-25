package fr.tp.n2.ex09_tri;

import java.util.Arrays;

public class TriABulles {
    public static void trier(int[] t) {
        int i = 0, n = t.length;
        boolean permutationNecessaire = true;
        while (i < n - 1) {
            permutationNecessaire = false;
            for (int j = 1; j < n - i; j++) {
                if (t[j - 1] > t[j]) {
                    int temp = t[j - 1];
                    t[j - 1] = t[j];
                    t[j] = temp;
                    permutationNecessaire = true;
                }
            }
            if (!permutationNecessaire) {
                break;
            }
            i++;
        }
    }

    static void main() {
        int[] t = new int[]{25, -12, 8, 3, -14};
        trier(t);
        System.out.println(Arrays.toString(t));
    }
}
