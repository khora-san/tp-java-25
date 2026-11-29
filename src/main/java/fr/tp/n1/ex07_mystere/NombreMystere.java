package fr.tp.n1.ex07_mystere;

import java.util.Scanner;

public class NombreMystere {

    public static String comparer(int secret, int proposition) {
        if (proposition < secret) {
            return "C'est plus";
        }
        if (proposition > secret) {
            return "C'est moins";
        } else return "Gagné";
    }

//    static void main() {
//        int max = Integer.MIN_VALUE;
//        int min = Integer.MAX_VALUE;
//        for (int i = 0; i < 10000; i++) {
//            int nb = (int) (Math.random() * 100) + 1;
//            if (nb > max) {
//                max = nb;
//            }
//            if (nb < min) {
//                min = nb;
//            }
//        }
//        System.out.println(min + " , " + max);
//    }
//}

    static void main() {
        int secret = (int) (Math.random() * 100) + 1;
        int compteur = 0;
        boolean gagne = false;

        do {
            Scanner sc = new Scanner(System.in);
            System.out.println("Choisissez un numéro:");
            int proposition = Integer.parseInt(sc.nextLine());
            System.out.println(comparer(secret, proposition));
            compteur++;
            if (proposition == secret) {
                System.out.println("Vous avez gagné en " + compteur + " coups.");
                gagne = true;
            }
        } while (!gagne);
    }
}
