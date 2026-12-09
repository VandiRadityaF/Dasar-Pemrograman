public class percobaan1_29 {
    public static int faktorialr(int n){
            if (n==0){
                return(1);
            }else{
                return(n * faktorialr(n -1));
            }
    }
    static int faktoriali(int n){
        int faktor = 1;
        for (int i = n;i>=1;i--){
            faktor = faktor * i;
        }
        return faktor;
    }
     public static void main(String[] args){
        System.out.println(faktorialr(5));
        System.out.println(faktoriali(5));
        System.out.println(faktorialrekursif(5));
    }
    static int faktorialrekursif(int n) {
    if (n == 0) {
        return (1);
    } else {
        return (n * faktorialrekursif(n - 1));
    }
}
}