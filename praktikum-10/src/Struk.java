public class Struk implements Cetak {
    private double total;

    public Struk(double total) {
        this.total = total;
    }

    @Override
    public void cetak() {
        System.out.println("Mencetak struk, total: " + total);
    }
}