import java.util.Scanner;

public class Kasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaBarang = "";
        int pilihan, harga = 0, jumlah, totalBelanja = 0;
        double diskon = 0, totalBayar = 0;
        char lagi;

        System.out.println("=== Program Kasir Sederhana ===");

        do {
            System.out.println("\nPilih barang yang ingin dibeli:");
            System.out.println("1. Indomie Goreng (Rp 3.500)");
            System.out.println("2. Sabun Lifebuoy (Rp 7.000)");
            System.out.println("3. Minyak Goreng 1L (Rp 10.000)");
            System.out.println("4. Gula 1kg (Rp 16.000)");
            System.out.print("Masukkan pilihan (1-4): ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    namaBarang = "Indomie Goreng";
                    harga = 3500;
                    break;
                case 2:
                    namaBarang = "Sabun Lifebuoy";
                    harga = 7000;
                    break;
                case 3:
                    namaBarang = "Minyak Goreng 1L";
                    harga = 10000;
                    break;
                case 4:
                    namaBarang = "Gula 1kg";
                    harga = 16000;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    harga = 0;
                    break;
            }

            if (harga > 0) {
                System.out.print("Masukkan jumlah barang: ");
                jumlah = input.nextInt();

                totalBelanja = harga * jumlah;

                // Diskon 10% jika belanja lebih dari 50 ribu
                if (totalBelanja > 50000) {
                    diskon = 0.1 * totalBelanja;
                } else {
                    diskon = 0;
                }

                totalBayar = totalBelanja - diskon;

                System.out.println("\n===== Struk Belanja =====");
                System.out.println("Nama Barang : " + namaBarang);
                System.out.println("Harga       : Rp " + harga);
                System.out.println("Jumlah      : " + jumlah);
                System.out.println("Total       : Rp " + totalBelanja);
                System.out.println("Diskon      : Rp " + diskon);
                System.out.println("Total Bayar : Rp " + totalBayar);
                System.out.println("==========================");
            }

            System.out.print("\nApakah ingin belanja lagi? (y/n): ");
            lagi = input.next().charAt(0);

        } while (lagi == 'y' || lagi == 'Y');

        System.out.println("\nTerima kasih sudah berbelanja!");
        input.close();
    }
}
