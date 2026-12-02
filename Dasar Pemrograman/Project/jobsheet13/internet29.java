import java.util.Scanner;
public class internet29{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] hasiluji = new int[5];
        int jumlahgagal=0;
        for (int i=0;i<5;i++){
            System.out.println("uji ke:"+(i+1)+"mbps");
            hasiluji[i] = sc.nextInt();
            if (hasiluji[i]==0){
                jumlahgagal++;
            }
        }
         double rataRata = hitungRataRata(hasiluji, jumlahgagal);
        String status = tentukanStatus(rataRata);

        System.out.println("Jumlah uji gagal: " + jumlahgagal);
        System.out.println("Rata-rata uji berhasil: " + rataRata);
        System.out.println("Status: " + status);

        sc.close();
    }
    public static double hitungRataRata(int[] hasiluji, int jumlahgagal){
            double total = 0;
            int jumlahberhasil = hasiluji.length - jumlahgagal;
            for (int hasil : hasiluji){
                total += hasil;
            }
            if (jumlahberhasil == 0){
                return 0;
            }
            return total / jumlahberhasil;
}
    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
}