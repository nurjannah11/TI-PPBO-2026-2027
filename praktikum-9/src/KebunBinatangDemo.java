public class KebunBinatangDemo {
    public static void main(String[] args) {
        // Langkah 3: override
        Kucing k = new Kucing("Milo");
        Anjing a = new Anjing("Rex");
        k.bersuara();
        a.bersuara();

        // Langkah 4: reference Hewan, object subclass
        Hewan h1 = new Kucing("Milo");
        Hewan h2 = new Anjing("Rex");
        h1.bersuara();
        h2.bersuara();

        // Langkah 5 + Latihan 1: array polimorfik
        Hewan[] daftarHewan = {
                new Kucing("Milo"),
                new Anjing("Rex"),
                new Kucing("Oyen"),
                new Bebek("Donal"),

        };
        for (Hewan h : daftarHewan) {
            h.bersuara(); // versi sesuai object aslinya
        }
    }
}