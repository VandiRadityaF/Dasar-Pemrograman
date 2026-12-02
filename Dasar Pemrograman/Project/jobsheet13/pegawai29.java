import java.util.Scanner;
public class pegawai29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();
        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();
            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }
        System.out.println();
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);
            System.out.println(namaPegawai[i] + " (baris " + i + "): total " + totalJam
                    + ", terbanyak " + terbanyak + ", " + status + ".");
        }
        int[] totalPerHari = new int[5];
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari[j] += jamKerja[i][j];
            }
        }
        int hariTertinggi = 0;
        for (int j = 1; j < 5; j++) {
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.print("Total per kolom (hari 1-5): ");
        for (int j = 0; j < 5; j++) {
            System.out.print(totalPerHari[j]);
            if (j < 4) {
                System.out.print(", ");
            }
        }
        System.out.println(" — hari tertinggi adalah hari " + (hariTertinggi + 1) + ".");
        sc.close();
    }
    public static int cariJamTerbanyak(int[] jamSatuPegawai) {
        int max = jamSatuPegawai[0];
        for (int i = 1; i < jamSatuPegawai.length; i++) {
            if (jamSatuPegawai[i] > max) {
                max = jamSatuPegawai[i];
            }
        }
        return max;
    }
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}