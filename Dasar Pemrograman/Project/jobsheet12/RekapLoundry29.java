import java.util.Scanner;
public class RekapLoundry29 {
    static void inputData(int[][] data, String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n==================== REKAP BERAT CUCIAN (KG) ====================");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf(" %-8s", hari[j]);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-8d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %-8d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);
        for (int i = 1; i < data.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }
    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;
        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }
        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }
    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemuaPendapatan = 0;
        System.out.println("\n=== Pendapatan Setiap Layanan ===");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * harga[i];
            totalSemuaPendapatan += pendapatan;
            System.out.println(layanan[i] + " (" + beratLayanan + " kg): Rp" + pendapatan);
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalSemuaPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];
        inputData(data, layanan, hari);
        tampilTabel(data, layanan, harga, hari);
        System.out.println("\n=== Total Berat Per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        tampilLayananTertinggi(data, layanan);
        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);
        tampilPendapatan(data, layanan, harga);
    }
}