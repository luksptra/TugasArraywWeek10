import java.util.Scanner;

public class tugas1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] nilai = new int[5];

        for (int i = 0; i < nilai.length; i++){
        System.out.print("Nilai ke-" + (i + 1) + " : ");
        nilai[i] = in.nextInt();
        }
        int jumlah = 0;
        for (int i = 0; i < nilai.length; i++){
            jumlah += nilai[1];
        }
        double rata = (double) jumlah / nilai.length;
        System.out.println("Jumlah = " + jumlah);
        System.out.println("Rata-rata = " + rata);
    }
}
