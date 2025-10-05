import java.util.ArrayList;
import java.util.Scanner;


public class MainReservasi {
    static ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    static ArrayList<Penyewa> daftarPenyewa = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilih;
        do {
            System.out.println("\n=== SISTEM RESERVASI KENDARAAN ===");
            System.out.println("1. Tambah Data Kendaraan");
            System.out.println("2. Tambah Data Penyewa");
            System.out.println("3. Lakukan Penyewaan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tambahKendaraan();
                    break;
                case 2:
                    tambahPenyewa();
                    break;
                case 3:
                    lakukanPenyewaan();
                    break;
                case 4:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 4);
    }

    public static void tambahKendaraan() {
        System.out.print("Jenis (1=Mobil, 2=Motor): ");
        int jenis = input.nextInt();
        input.nextLine();

        System.out.print("No Plat   : ");
        String plat = input.nextLine();
        System.out.print("Merk      : ");
        String merk = input.nextLine();
        System.out.print("Harga/hari: ");
        double harga = input.nextDouble();

        if (jenis == 1) {
            System.out.print("Kapasitas Penumpang: ");
            int kap = input.nextInt();
            daftarKendaraan.add(new Mobil(plat, merk, harga, kap));
        } else {
            System.out.print("Kapasitas Mesin (cc): ");
            int cc = input.nextInt();
            daftarKendaraan.add(new Motor(plat, merk, harga, cc));
        }

        System.out.println("Kendaraan berhasil ditambahkan!");
    }

    public static void tambahPenyewa() {
        System.out.print("Nama Penyewa: ");
        String nama = input.nextLine();
        System.out.print("No KTP: ");
        String ktp = input.nextLine();
        daftarPenyewa.add(new Penyewa(nama, ktp));
        System.out.println("Penyewa berhasil ditambahkan!");
    }

    public static void lakukanPenyewaan() {
        if (daftarKendaraan.isEmpty() || daftarPenyewa.isEmpty()) {
            System.out.println("Data kendaraan atau penyewa belum ada!");
            return;
        }

        System.out.println("Pilih penyewa (0-" + (daftarPenyewa.size()-1) + "):");
        for (int i = 0; i < daftarPenyewa.size(); i++) {
            System.out.println(i + ". " + daftarPenyewa.get(i).getNama());
        }
        int idxPenyewa = input.nextInt();

        System.out.println("Pilih kendaraan (0-" + (daftarKendaraan.size()-1) + "):");
        for (int i = 0; i < daftarKendaraan.size(); i++) {
            System.out.println(i + ". " + daftarKendaraan.get(i).getMerk());
        }
        int idxKendaraan = input.nextInt();

        System.out.print("Lama sewa (hari): ");
        int lama = input.nextInt();

        Transaksi trx = new Transaksi(
            daftarPenyewa.get(idxPenyewa),
            daftarKendaraan.get(idxKendaraan),
            lama
        );
        trx.tampilkanDetail();
    }
}