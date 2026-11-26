public abstract class MetodePembayaran {

    protected String namaMetode;

    // Constructor
    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    // Abstract method untuk menghitung biaya admin
    public abstract double hitungBiayaAdmin(double jumlah);

    // Method untuk memproses pembayaran
    public void prosesPembayaran(double jumlah) {
        double biayaAdmin = hitungBiayaAdmin(jumlah);
        double total = jumlah + biayaAdmin;

        System.out.println("Metode Pembayaran : " + namaMetode);
        System.out.println("Jumlah Belanja    : Rp" + String.format("%,.0f", jumlah));
        System.out.println("Biaya Admin       : Rp" + String.format("%,.0f", biayaAdmin));
        System.out.println("Total Pembayaran  : Rp" + String.format("%,.0f", total));
    }
}