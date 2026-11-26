public class KartuKredit extends MetodePembayaran implements BisaCashback {

    public KartuKredit() {
        super("Kartu Kredit");
    }

    // Biaya admin sebesar 2%
    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return jumlah * 0.02;
    }

    // Cashback sebesar 1%
    @Override
    public double hitungCashback(double jumlah) {
        return jumlah * 0.01;
    }
}