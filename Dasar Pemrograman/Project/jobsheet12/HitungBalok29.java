import java.util.Scanner;
public class HitungBalok29{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int p, l, t, vol, L;
        System.out.println("masukan panjang :");
        p = sc.nextInt();
        System.out.println("masukan lebar:");
        l = sc.nextInt();
        System.out.println("masukan tinggi:");
        t = sc.nextInt();
        L=p*l;
        System.out.println("luas persegi panjang adalah"+L);
        vol=p*l*t;
        System.out.println("voleme persegi panjang adalah"+vol);
        sc.close();
    }
}
static int hitungLuas(int pjg, int lb){
    int  Luas = pjg * lb;
    return Luas;
}
static int hitungVolume(int tinggi, int a, int b){
    int volume = hitungLuas(a,b)* tinggi;
    return volume;
}
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int p, l, t, L, vol;

    System.out.println("masukan panjang:");
    p = sc.nextInt();
    System.out.println("masukan lebar:");
    l = sc.nextInt();
    System.out.println("msukan tinggi:");
    t = sc.nextInt();
    L = hitungLuas(p, l);
    System.out.println("luas persegi panjang adalah"+L);
    vol = hitungVolume(t, p, l);
    System.out.println("volume balok adalah "+vol);
    sc.close();
}