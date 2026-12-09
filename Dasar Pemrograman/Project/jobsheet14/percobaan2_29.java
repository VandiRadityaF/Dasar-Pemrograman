import java.util.Scanner;
public class percobaan2_29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("masukan angka");
        int x = sc.nextInt();
        System.out.println("masukan pangkat");
        int y = sc.nextInt();
        int hasil = hitungpangkat(x, y);
        System.out.println("hasil dari "+x+" pangkat "+y+" adalah "+hasil);
    }
    static int hitungpangkat(int x, int y){
        if (y==0){
            return 1;
        }else {
            return (x*hitungpangkat(x, y-1));
        }
    }
    static int hitungPangkat(int x, int y) {
    if (y == 0) {
        System.out.print("1 = ");
        return (1);
    } else {
        System.out.print(x + "x");
        return (x * hitungPangkat(x, y - 1));
    }
}
static int hitungPangkatIteratif(int x, int y) {
    int hasil = 1;
    for (int i = 1; i <= y; i++) {
        hasil = hasil * x;
    }
    return hasil;
}
}
