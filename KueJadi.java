public class KueJadi extends Kue {
    private double jumlah;

    public KueJadi(String nama, double harga, double jumlah) {
        super(nama, harga);
        this.jumlah = jumlah;
    }

    @Override
    public double hitungHarga() {
        return harga * jumlah * 2;
    }

    public double getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        return String.format(
                "Nama: %s, Harga Satuan: %.2f, Jumlah: %.0f, Harga Total: %.2f",
                nama,
                harga,
                jumlah,
                hitungHarga());
    }
}
