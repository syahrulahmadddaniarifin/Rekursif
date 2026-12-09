import java.util.Scanner;

public class Tugas1 {

    static int jumlahRekursif(int n, int awal) {
        if (n == 0) {                                
            return 0;
        } else {                                     
            return (awal + 2 * (n - 1)) + jumlahRekursif(n - 1, awal);
        }
    }

    static void cetakRekursif(int k, int n, int awal) {
        if (k > n) {                                 
            return;
        }
        System.out.print(awal + 2 * (k - 1));
        if (k < n) {
            System.out.print(" + ");
        }
        cetakRekursif(k + 1, n, awal);               
    }

    static int jumlahIteratif(int n, int awal) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += awal + 2 * (i - 1);
        }
        return total;
    }

    static void cetakIteratif(int n, int awal) {
        for (int i = 1; i <= n; i++) {
            System.out.print(awal + 2 * (i - 1));
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nomor absen: ");
        int absen = sc.nextInt();
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        int awal = (absen % 2 == 1) ? 1 : 2;
        System.out.println(awal == 1 ? "\nAbsen Ganjil" : "\nAbsen Genap");

        System.out.println("\nRekursif:");
        cetakRekursif(1, n, awal);
        System.out.println(" = " + jumlahRekursif(n, awal));

        System.out.println("\nIteratif:");
        cetakIteratif(n, awal);
        System.out.println(" = " + jumlahIteratif(n, awal));

        if (jumlahRekursif(n, awal) == jumlahIteratif(n, awal)) {
            System.out.println("\nHasil kedua fungsi sama.");
        } else {
            System.out.println("\nHasil kedua fungsi berbeda.");
        }

        sc.close();
    }
}