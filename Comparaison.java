public class Comparaison {
    public static void main(String[] args) {

        int a = 15;
        int b = 10;

        // Egalite ==
        if (a == b) {
            System.out.println("a est egal a b");
        } else {
            System.out.println("a est different de b");
        }

        // Difference !=
        if (a != b) {
            System.out.println("a est different de b");
        } else {
            System.out.println("a est egal a b");
        }

        // Strictement superieur >
        if (a > b) {
            System.out.println("a est superieur a b");
        } else {
            System.out.println("a n'est pas superieur a b");
        }

        // Strictement inferieur <
        if (a < b) {
            System.out.println("a est inferieur a b");
        } else {
            System.out.println("a n'est pas inferieur a b");
        }

        // Superieur ou egal >=
        if (a >= b) {
            System.out.println("a est superieur ou egal a b");
        } else {
            System.out.println("a est inferieur a b");
        }

        // Inferieur ou egal <=
        if (a <= b) {
            System.out.println("a est inferieur ou egal a b");
        } else {
            System.out.println("a est superieur a b");
        }
    }
}