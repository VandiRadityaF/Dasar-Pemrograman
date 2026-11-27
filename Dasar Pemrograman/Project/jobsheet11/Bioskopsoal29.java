import java.util.Scanner;
public class Bioskopsoal29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama;
        String[][] penonton = new String[4][2];
        while (true) {

            //2. Membuat menu utama
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("Menu\tFungsi");
            System.out.println("1\tInput data penonton");
            System.out.println("2\tTampilkan daftar penonton");
            System.out.println("3\tExit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();
            if (menu == 1) {
                System.out.print("Masukkan nama: ");
                nama = sc.nextLine();
                boolean berhasil = false;
                while (!berhasil) {
                    System.out.print("Masukkan baris: ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = sc.nextInt();
                    sc.nextLine();

                    //3. Memeriksa nomor baris dan kolom
                    if (baris < 1 || baris > 4 ||
                        kolom < 1 || kolom > 2) {
                        System.out.println("Baris atau kolom tidak tersedia!");
                    }
                    //4. Memeriksa kursi yang sudah terisi
                    else if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Kursi sudah terisi! Silakan pilih kursi lain.");
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data penonton berhasil disimpan!");
                        berhasil = true;
                    }
                }
            } else if (menu == 2) {

                //5. Menampilkan daftar penonton
                System.out.println("\n=== DAFTAR PENONTON ===");
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 2; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }

            } else if (menu == 3) {

                //2. Menu 3: Keluar dari program
                System.out.println("Terima kasih!");
                break;

            } else {
                System.out.println("Pilihan menu tidak tersedia!");
            }
        }

        sc.close();
    }
}
