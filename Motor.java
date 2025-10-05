class Motor extends Kendaraan implements Sewa {
    private int cc;

    public Motor(String noPlat, String merk, double hargaSewaPerHari, int cc) {
        super(noPlat, merk, hargaSewaPerHari);
        this.cc = cc;
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {
        return getHargaSewaPerHari() * lamaSewa * 0.9; // diskon 10%
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kapasitas Mesin : " + cc + " cc");
    }
}

