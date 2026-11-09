import java.util.Locale;

public class BangunDemo {
    public static void main(String[] args) {
        BangunDatar[] daftar = {
                new Lingkaran(7),
                new Persegi(5),
                new PersegiPanjang(8, 3),
                new Lingkaran(10),
                new Persegi(12)
        };

        double total = 0;
        BangunDatar terbesar = daftar[0];

        for (BangunDatar b : daftar) {
            b.tampilkanInfo();
            total += b.hitungLuas();
            if (b.hitungLuas() > terbesar.hitungLuas()) {
                terbesar = b;
            }
        }

        System.out.printf(Locale.US, "Total luas: %.2f%n", total);
        System.out.printf(Locale.US, "Luas terbesar: %s (%.2f)%n",
                terbesar.namaBangun, terbesar.hitungLuas());
    }
}