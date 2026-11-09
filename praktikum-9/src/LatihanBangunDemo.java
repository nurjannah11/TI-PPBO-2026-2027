public class LatihanBangunDemo {
    public static void main(String[] args) {
        BangunDatar[] daftar = { new Lingkaran(7), new Persegi(5) };

        double total = 0;
        for (BangunDatar b : daftar) {
            total += b.hitungLuas();
        }
        System.out.println("Total luas: " + total); // sekitar 178.938...
    }
}