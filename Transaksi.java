class Transaksi {
    private Penyewa penyewa;
    private Kendaraan kendaraan;
    private int lamaSewa;

    public Transaksi(Penyewa penyewa, Kendaraan kendaraan, int lamaSewa) {
        this.penyewa = penyewa;
        this.kendaraan = kendaraan;
        this.lamaSewa = lamaSewa;
    }

    public void tampilkanDetail() {
        System.out.println("===== DETAIL TRANSAKSI =====");
        penyewa.tampilkanInfo();
        kendaraan.tampilkanInfo();

        double total;
        if (kendaraan instanceof Sewa) {
            total = ((Sewa) kendaraan).hitungBiayaSewa(lamaSewa);
        } else {
            total = 0;
        }

        System.out.println("Lama Sewa   : " + lamaSewa + " hari");
        System.out.println("Total Biaya : Rp " + total);
    }
}