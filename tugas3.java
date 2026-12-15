import java.util.Scanner;

public class tugas3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] a = new int[6];
        
        for (int i = 0; i < a.length; i++) { System.out.print("Angka " + (i + 1) + ": "); a[i] = in.nextInt(); }
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[iMaks]) { iMaks = i; }
            if (a[i] < a[iMin]) { iMin = i; }
        }
        System.out.println("Maks " + a[iMaks] + " (indeks " + iMaks + "), min " + a[iMin] + " (indeks " + iMin + ")");
    }
}
