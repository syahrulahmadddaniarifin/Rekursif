import java.util.Locale;
import java.util.Scanner;

public class Tugas2 {

    static final Locale ID = Locale.forLanguageTag("id-ID");

    static double hitungDiskon(double harga, int tahap, int ke) {
        if (ke > tahap) {                            
            return harga;
        } else {                                     
            double hargaBaru = harga * 0.9;          
            System.out.println("Harga setelah diskon tahap " + ke + ": Rp"
                    + String.format(ID, "%.2f", hargaBaru));
            return hitungDiskon(hargaBaru, tahap, ke + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskon(hargaAwal, tahap, 1);

        System.out.println("\nHarga akhir: Rp" + String.format(ID, "%.2f", hargaAkhir));

        sc.close();
    }
}