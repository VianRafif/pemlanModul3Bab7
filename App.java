import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Kue[] kueArray = new Kue[20];
        ArrayList<KuePesanan> pesananList = new ArrayList<>();
        ArrayList<KueJadi> jadiList = new ArrayList<>();

        kueArray[0] = new KuePesanan("Blackforest", 120000, 1.5);
        kueArray[1] = new KueJadi("Lapis Surabaya", 85000, 2);
        kueArray[2] = new KuePesanan("Cheesecake", 150000, 0.8);
        kueArray[3] = new KueJadi("Brownies", 25000, 5);
        kueArray[4] = new KuePesanan("Red Velvet", 130000, 1.2);
        kueArray[5] = new KueJadi("Pancake", 20000, 10);
        kueArray[6] = new KuePesanan("Tiramisu", 140000, 0.7);
        kueArray[7] = new KueJadi("Kue Kering", 30000, 8);
        kueArray[8] = new KuePesanan("Kue Ulang Tahun", 175000, 2.0);
        kueArray[9] = new KueJadi("Donat", 12000, 12);
        kueArray[10] = new KuePesanan("Opera Cake", 160000, 1.1);
        kueArray[11] = new KueJadi("Kue Lumpur", 22000, 7);
        kueArray[12] = new KuePesanan("Bolu Kukus", 90000, 1.4);
        kueArray[13] = new KueJadi("Roti Sobek", 18000, 15);
        kueArray[14] = new KuePesanan("Macaron", 200000, 0.4);
        kueArray[15] = new KueJadi("Onde-Onde", 15000, 20);
        kueArray[16] = new KuePesanan("Kue Cubit", 50000, 0.6);
        kueArray[17] = new KueJadi("Donat Kentang", 18000, 10);
        kueArray[18] = new KuePesanan("Cupcake", 85000, 0.9);
        kueArray[19] = new KueJadi("Puding", 27000, 6);

        double totalHargaAll = 0;
        double totalHargaPesanan = 0;
        double totalBeratPesanan = 0;
        double totalHargaJadi = 0;
        double totalJumlahJadi = 0;
        Kue kueTermahal = kueArray[0];

        for (Kue kue : kueArray) {
            double hargaAkhir = kue.hitungHarga();
            if (kue instanceof KuePesanan) {
                pesananList.add((KuePesanan) kue);
                totalHargaPesanan += hargaAkhir;
                totalBeratPesanan += ((KuePesanan) kue).getBerat();
            } else if (kue instanceof KueJadi) {
                jadiList.add((KueJadi) kue);
                totalHargaJadi += hargaAkhir;
                totalJumlahJadi += ((KueJadi) kue).getJumlah();
            }
            totalHargaAll += hargaAkhir;
            if (hargaAkhir > kueTermahal.hitungHarga()) {
                kueTermahal = kue;
            }
        }

        System.out.println("====Daftar Kue:====\n");
        System.out.println("Kue Pesanan:\n");
        for (KuePesanan kue : pesananList) {
            System.out.println(kue.toString());
        }
        System.out.println();

        System.out.println("Kue Jadi:\n");
        for (KueJadi kue : jadiList) {
            System.out.println(kue.toString());
        }
        System.out.println();

        System.out.println("====Informasi Semua Kue====\n");
        System.out.printf("Total harga semua kue: %.2f\n", totalHargaAll);
        System.out.printf("Total harga KuePesanan: %.2f\n", totalHargaPesanan);
        System.out.printf("Total berat KuePesanan: %.2f kg\n", totalBeratPesanan);
        System.out.printf("Total harga KueJadi: %.2f\n", totalHargaJadi);
        System.out.printf("Total jumlah KueJadi: %.0f\n", totalJumlahJadi);
        System.out.println("Kue dengan harga termahal:");
        System.out.println(kueTermahal.toString());
    }
}
