public class LatihanDemo {
    public static void main(String[] args) {
        // Latihan 1
        Kucing kucing = new Kucing("Tom");
        Anjing anjing = new Anjing("Rex");
        kucing.bersuara();
        anjing.bersuara();

        // Latihan 2-4
        Mobil mobil = new Mobil("Toyota", 180, 4);
        Motor motor = new Motor("Honda", 120, "Matic");
        mobil.tampilkanInfo();

        // Latihan 5
        AkunPremium akun = new AkunPremium("budi01", 5000000, 2000000);
        akun.cekLimit();
    }
}