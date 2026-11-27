import java.util.Arrays;
public class Numbers29{
    public static void main(String[] args) {
      int [][] mynumbers = new int[3][];
      mynumbers[0] = new int[5];
      mynumbers[1] = new int[3];
      mynumbers[2] = new int[1];

      for (int i =0;i<mynumbers.length;i++){
        System.out.println(Arrays.toString(mynumbers[i]));
      }
      //soal5
      for (int i = 0; i < mynumbers.length; i++) {
    System.out.println("Panjang baris ke-" + (i + 1) + ": " + mynumbers[i].length);}

    //diskusi
    int[][] salinan = new int[mynumbers.length][];

    for (int i = 0; i < mynumbers.length; i++) {
    salinan[i] = mynumbers[i].clone();
}
    }}