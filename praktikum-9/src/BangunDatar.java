import java.util.Locale;

public class BangunDatar {
    protected String namaBangun;

    public BangunDatar(String namaBangun) {
        this.namaBangun = namaBangun;
    }

    public double hitungLuas() {
        return 0;
    }

    public double hitungKeliling() {
        return 0;
    }

    // tidak di-override, tapi hasilnya polimorfik
    public void tampilkanInfo() {
        System.out.printf(Locale.US, "%s | Luas: %.2f | Keliling: %.2f%n",
                namaBangun, hitungLuas(), hitungKeliling());
    }
}