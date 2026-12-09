import java.util.Scanner;
public class tugas1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("masukan angka:");
        int n = sc.nextInt();
        System.out.println("rekursif");
        for (int i=1;i<=n;i++){
            System.out.print((2*i-1) + "+");
        }
        System.out.println();
        System.out.println("jumlah bilangan ganjil: " + hitungganjil(n));
        System.out.println();
        System.out.println("iteratif");
        for (int i=1;i<=n;i++){
            System.out.print((2*i-1) + "+");}
        System.out.println();
        System.out.println("jumlah bilangan ganjil: " + hitungganjili(n));
    }
    static int hitungganjil(int n){
        if (n==1){
            return 1;
        }else{
            return (2*n-1+hitungganjil(n-1));
        }
    }
    static int hitungganjili(int n){
        int ganjil = 0;
        for (int i=1;i<=n;i++){
            ganjil = ganjil + (2*i-1);
        }
        return ganjil;
    } 
}