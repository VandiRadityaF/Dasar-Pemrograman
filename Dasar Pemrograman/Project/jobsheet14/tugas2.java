import java.util.Scanner;
public class tugas2 {
    static double hitungDiskon(double harga, int sisaTahap, int totalTahap) {
        if (sisaTahap == 0) {
            return harga;
        }
        double hargaBaru = harga * 0.9;
        int tahapKe = totalTahap - sisaTahap + 1;
        System.out.printf("Harga setelah diskon tahap %d: Rp%.2f%n", tahapKe, hargaBaru);
        return hitungDiskon(hargaBaru, sisaTahap - 1, totalTahap);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();
        System.out.println();
        double hargaAkhir = hitungDiskon(hargaAwal, jumlahTahap, jumlahTahap);
        System.out.printf("Harga akhir: Rp", hargaAkhir);
    }
}