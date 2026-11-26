public class EWallet extends MetodePembayaran implements BisaCashback {

    public EWallet() {
        super("E-Wallet");
    }

    // Biaya admin tetap Rp1.000
    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 1000;
    }

    // Cashback 5%, maksimal Rp20.000
    @Override
    public double hitungCashback(double jumlah) {
        double cashback = jumlah * 0.05;

        if (cashback > 20000) {
            cashback = 20000;
        }

        return cashback;
    }
}