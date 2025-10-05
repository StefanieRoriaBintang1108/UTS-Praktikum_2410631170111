class Mobil extends Kendaraan implements Sewa {
    private int kapasitasPenumpang;

    public Mobil(String noPlat, String merk, double hargaSewaPerHari, int kapasitasPenumpang) {
        super(noPlat, merk, hargaSewaPerHari);
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {
        return getHargaSewaPerHari() * lamaSewa;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kapasitas  : " + kapasitasPenumpang + " orang");
    }
}
