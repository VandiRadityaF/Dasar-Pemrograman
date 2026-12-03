import java.util.Scanner;
public class hitungtotalharga29_2 {
    public static void menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan);
        if (isMember) {
            System.out.println("Anda adalah member dapatkan diskon 10% untuk setiap pembelian");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static int hitungTotalHarga(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    //NO 4
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;
        if (kodePromo.equals("DISKON50")) {
            diskonPromo = (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPromo = (total * 30) / 100;
        } else {
            System.out.println("Kode promo invalid");
        }
        int diskonMember = 0;
        if (isMember) {
            diskonMember = (total * 10) / 100;
        }
        return diskonPromo + diskonMember;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;
        menu("Andi", isMember);
        //NO 3
        int totalHarga = 0; 
        String lanjut;

        do { 
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalHarga += hitungTotalHarga(pilihanMenu, banyakItem); // Soal 3a
            }
            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            lanjut = sc.next();
        } while (lanjut.equalsIgnoreCase("y"));
        //NO 4
        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();
        int besarDiskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int totalBayar = totalHarga - besarDiskon;
        System.out.println("Total harga  : Rp" + totalHarga);
        System.out.println("Besar diskon : Rp" + besarDiskon);
        System.out.println("Total bayar  : Rp" + totalBayar);
        sc.close();
    }
}