import java.util.Scanner;
public class nilaiMhs29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;
        do {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();
            double kuis = inputNilaiValid(sc, "Masukkan nilai Kuis (0-100): ");
            double uts = inputNilaiValid(sc, "Masukkan nilai UTS (0-100): ");
            double uas = inputNilaiValid(sc, "Masukkan nilai UAS (0-100): ");
            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                tugas[i] = inputNilaiValid(sc, "Masukkan nilai Tugas ke-" + (i + 1) + " (0-100): ");
                totalTugas += tugas[i];
            }
            double rataRataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataRataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Mahasiswa: %s | NA: %.2f | Status: %s%n", nama, na, status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.nextLine().trim();
        } while (tambah.equalsIgnoreCase("y"));
        System.out.println("\n=== Rekap Akhir ===");
        System.out.println("Jumlah mahasiswa: " + jumlahMahasiswa);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
        sc.close();
    }
    public static double inputNilaiValid(Scanner sc, String prompt) {
        double nilai;
        while (true) {
            System.out.print(prompt);
            nilai = sc.nextDouble();
            sc.nextLine();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            } else {
                System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
            }
        }
    }
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataRataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataRataTugas);
    }
    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}