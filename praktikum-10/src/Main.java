import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("     SISTEM PEMBAYARAN TOKO");
        System.out.println("==================================");

        System.out.print("Masukkan jumlah belanja (minimal Rp10.000.000): Rp");
        double jumlahBelanja = input.nextDouble();

        if (jumlahBelanja < 10000000) {
            System.out.println("Jumlah belanja minimal Rp10.000.000!");
            input.close();
            return;
        }

        // Array berisi 4 objek metode pembayaran
        MetodePembayaran[] metode = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new Tunai()
        };

        double totalTermurah = Double.MAX_VALUE;
        int indexTermurah = 0;

        System.out.println("\n========== DAFTAR PEMBAYARAN ==========");

        // Polymorphism
        for (int i = 0; i < metode.length; i++) {

            double admin = metode[i].hitungBiayaAdmin(jumlahBelanja);
            double cashback = 0;

            // instanceof dan casting
            if (metode[i] instanceof BisaCashback) {
                BisaCashback promo = (BisaCashback) metode[i];
                cashback = promo.hitungCashback(jumlahBelanja);
            }

            double total = jumlahBelanja + admin - cashback;

            System.out.println("\nMetode: " + metode[i].namaMetode);
            System.out.printf("Biaya Admin : Rp%.0f%n", admin);
            System.out.printf("Cashback    : Rp%.0f%n", cashback);
            System.out.printf("Total Bersih: Rp%.0f%n", total);

            if (total < totalTermurah) {
                totalTermurah = total;
                indexTermurah = i;
            }
        }

        System.out.println("\n==================================");
        System.out.println("METODE PEMBAYARAN TERMURAH");
        System.out.println("Metode       : " + metode[indexTermurah].namaMetode);
        System.out.printf("Total Bersih : Rp%.0f%n", totalTermurah);
        System.out.println("==================================");

        input.close();
    }
}