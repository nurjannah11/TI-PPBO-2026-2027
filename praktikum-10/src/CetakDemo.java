public class CetakDemo {
    public static void main(String[] args) {
        Cetak[] daftar = {
                new Laporan("Praktikum 10"),
                new Struk(75000),
        };

        for (Cetak c : daftar) {
            c.cetak();
        }
    }
}