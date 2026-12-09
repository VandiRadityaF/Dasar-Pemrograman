import java.util.Scanner;
public class p {
    static int totalRekursif(int n) {
        if (n == 1) {
            System.out.print("1");
            return 1;
        } else {
            int hasilSebelumnya = totalRekursif(n - 1);
            int bilanganGanjil = 2 * n - 1;
            System.out.print(" + " + bilanganGanjil);
            return hasilSebelumnya + bilanganGanjil;
        }
    }

    static int totalIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int bilanganGanjil = 2 * i - 1;
            total += bilanganGanjil;
            if (i > 1) {
                System.out.print(" + ");
            }
            System.out.print(bilanganGanjil);
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("\nRekursif:");
        int hasilRekursif = totalRekursif(n);
        System.out.println(" = " + hasilRekursif);

        System.out.println("\nIteratif:");
        int hasilIteratif = totalIteratif(n);
        System.out.println(" = " + hasilIteratif);

        System.out.println();
        if (hasilRekursif == hasilIteratif) {
            System.out.println("Hasil perhitungan fungsi rekursif dan iteratif sama (" + hasilRekursif + ").");
        } else {
            System.out.println("Hasil perhitungan berbeda: rekursif = " + hasilRekursif + ", iteratif = " + hasilIteratif);
        }
    }
}