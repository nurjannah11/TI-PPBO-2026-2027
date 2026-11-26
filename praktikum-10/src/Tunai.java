public class Tunai extends MetodePembayaran {

    // Constructor
    public Tunai() {
        super("Tunai");
    }

    // Biaya admin tunai adalah 0
    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 0;
    }
}