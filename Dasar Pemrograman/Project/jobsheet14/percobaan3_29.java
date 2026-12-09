import java.util.Scanner;
public class percobaan3_29 {
    static double hitungLaba (int saldo, int tahun){
        if (tahun==0){
            return (saldo);
        }else{
            return (1.11 * hitungLaba (saldo, tahun - 1));
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("masukan saldo awal:");
        int saldo = sc.nextInt();
        System.out.println("lamanya investasi (tahun):");
        int tahun = sc.nextInt();
        System.out.println("saldo awal: " + saldo);
        System.out.println("lamanya investasi: " + tahun);
        System.out.println("saldo akhir: " + hitungLaba(saldo, tahun));
    }
    static double hitungLaba(double saldo, int tahun, double persenLaba) {
    if (tahun == 0) {
        return (saldo);
    } else {
        return ((1 + (persenLaba / 100)) * hitungLaba(saldo, tahun - 1, persenLaba));
    }
}

}