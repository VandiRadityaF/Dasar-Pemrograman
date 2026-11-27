import java.util.Scanner;
public class tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;
        int[][] hasilSurvei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];
        double totalKeseluruhan = 0;
        System.out.println("=== INPUT DATA SURVEI (Skala 1-5) ===");
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("Responden ke-" + (i + 1) + ":");
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                System.out.print("  Pertanyaan " + (j + 1) + ": ");
                hasilSurvei[i][j] = sc.nextInt();
                totalKeseluruhan += hasilSurvei[i][j];
            }
        }
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            double totalPerResponden = 0;
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                totalPerResponden += hasilSurvei[i][j];
            }
            double rataResponden = totalPerResponden / JUMLAH_PERTANYAAN;
            System.out.printf("Responden %d: %.2f\n", (i + 1), rataResponden);
        }
        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double totalPerPertanyaan = 0;
            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                totalPerPertanyaan += hasilSurvei[i][j];
            }
            double rataPertanyaan = totalPerPertanyaan / JUMLAH_RESPONDEN;
            System.out.printf("Pertanyaan %d: %.2f\n", (j + 1), rataPertanyaan);
        }
        double rataKeseluruhan = totalKeseluruhan / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);
        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.printf("Rata-rata keseluruhan: %.2f\n", rataKeseluruhan);
        sc.close();
    }
}