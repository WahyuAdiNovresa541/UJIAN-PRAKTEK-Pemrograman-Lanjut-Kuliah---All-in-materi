public class Motor extends Kendaraan {
    private String jenisTransmisi;

    public Motor (String kodeKendaraan, String namaKendaraan, double hargaSewaPerHari, String jenisTransmisi) {
        super(kodeKendaraan, namaKendaraan, hargaSewaPerHari);
        this.jenisTransmisi = jenisTransmisi;
    }

    @Override
    public double hitungBiaya(int lamaSewa) {
        double total = lamaSewa * getHargaSewaPerHari();
        if (lamaSewa > 7) {
            total *= 0.9;
        }

        if (jenisTransmisi.equalsIgnoreCase("Metik")) {
            total += (10000 * lamaSewa);
        }

        return total;
    }

    @Override
    public void tampilanInfo() {
        System.out.println("[MOTOR] kode: " + getKodeKendaraan() 
        + " | Nama: " + getNamaKendaraan() + " | Transmisi: " + jenisTransmisi + " | Tarif: Rp" + String.format("%,.0f", getHargaSewaPerHari()) + "/hari" + " | Status: " + (isTersedia() ? "Tersedia" : "Disewa"));
    }
}
