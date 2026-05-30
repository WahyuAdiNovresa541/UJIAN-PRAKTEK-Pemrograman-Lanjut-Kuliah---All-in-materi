public class Mobil extends Kendaraan {
    private int jumlahKursi;

    public Mobil (String kodeKendaraan, String namaKendaraan, double hargaSewaPerHari, int jumlahKursi) {
        super(kodeKendaraan, namaKendaraan, hargaSewaPerHari);
        this.jumlahKursi = jumlahKursi;
    }

    @Override
    public double hitungBiaya(int lamaSewa) {
        double total = lamaSewa * getHargaSewaPerHari();
        if (lamaSewa > 7) {
            total *= 0.9;
        }

        if (jumlahKursi > 5) {
            total += 50000;
        }

        return total;
    }

    @Override
    public void tampilanInfo() {
        System.out.println("[MOBIL] kode: " + getKodeKendaraan() 
        + " | Nama: " + getNamaKendaraan() + " | Kursi: " + jumlahKursi + " | Tarif: Rp" + String.format("%,.0f", getHargaSewaPerHari()) + "/hari" + " | Status: " + (isTersedia() ? "Tersedia" : "Disewa"));
    }
}
