class Kendaraan {
    private String noPlat;
    private String merk;
    private double hargaSewaPerHari;

    public Kendaraan(String noPlat, String merk, double hargaSewaPerHari) {
        this.noPlat = noPlat;
        this.merk = merk;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    // Getter & Setter
    public String getNoPlat() { return noPlat; }
    public String getMerk() { return merk; }
    public double getHargaSewaPerHari() { return hargaSewaPerHari; }

    public void tampilkanInfo() {
        System.out.println("No. Plat   : " + noPlat);
        System.out.println("Merk       : " + merk);
        System.out.println("Harga Sewa : " + hargaSewaPerHari);
    }
}
