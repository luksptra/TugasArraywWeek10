import java.util.Scanner;
public class tugas4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] a = {17, 9, 35, 24, 8, 19};
        System.out.print("Cari: ");
        int t = in.nextInt(), pos = -1;
        for (int i = 0; i < a.length && pos == -1; i++) { if (a[i] == t) { pos = i; } }
        System.out.println(pos == -1 ? t + " tidak ditemukan" : t + " ada di indeks " + pos);
    }
}
