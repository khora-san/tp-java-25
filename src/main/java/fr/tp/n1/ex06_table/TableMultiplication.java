package fr.tp.n1.ex06_table;

public class TableMultiplication {
    public static String table(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            sb.append(String.format("%d x %d = %d\n", i, n, n * i));
        }
        // suppression du saut de ligne final \n
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    // petits tests de mise en forme
    static void main() {
        System.out.println(table(7));

    }
}