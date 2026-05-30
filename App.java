import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private static ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    private static Scanner scan = new Scanner(System.in);
    
    public static void main(String[] args) throws Exception {
        daftarKendaraan.add(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        daftarKendaraan.add(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        daftarKendaraan.add(new Mobil("MBL03", "Honda Brio", 280000, 5));
        daftarKendaraan.add(new Mobil("MBL05", "HRV Shand Khaki", 480000, 4));
        daftarKendaraan.add(new Motor("MTR01", "Honda Vario", 80000, "Metik"));
        daftarKendaraan.add(new Motor("MTR02", "Yamaha NMAX", 100000, "Metik"));
        daftarKendaraan.add(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));
    
    int menu;
    do { 
        System.out.println("\n=== SISTEM RENTAL GO-DRIVE ===");
        System.out.println("1. Tambah Data Kendaraan");
        System.out.println("2. Tampilkan Semua Kendaraan");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Pengembalian Kendaraan");
        System.out.println("5. Keluar");
        System.out.print("Silahkan Pilih Menu : ");
        menu = scan.nextInt();
        scan.nextLine();
        
        switch (menu) {
            case 1 :
                tambahKendaraan();
                break;
            
            case 2 :
                tampilkanSemuaKendaraan();
                break;

            case 3 :
                sewaKendaraan();
                break;

            case 4 :
                kembalikanKendaraan();
                break;

            case 5 :
                System.out.println("[INFO] Terima kasih, datang lagi...");
                System.out.println();
                break;

            default:
                System.out.println("[INFO] Pilihan Tidak Valid");
                System.out.println();
                break;
        }

    } while (menu != 5);
    }

    private static void tambahKendaraan() {
        System.out.print("Masukkan jenis Kendaraan (Mobil / Motor): ");
            String jenis = scan.nextLine();
        System.out.print("Masukkan kode Kendaraan: ");
            String kode = scan.nextLine();
        System.out.print("Masukkan nama Kendaraan: ");
            String nama = scan.nextLine();
        System.out.print("Masukkan harga sewa per hari: ");
            double harga = scan.nextDouble();
            scan.nextLine();

        if (jenis.equalsIgnoreCase("mobil")) {
            System.out.print("Masukan kapasitas kursi: ");
                int kursi = scan.nextInt();
                scan.nextLine();
                daftarKendaraan.add(new Mobil(kode, nama, harga, kursi));
        } else if (jenis.equalsIgnoreCase("motor")) {
            System.out.print("Jenis Transmisi (Metik/manual): ");
                String transmisi = scan.nextLine();
                daftarKendaraan.add(new Motor(kode, nama, harga, transmisi));
                System.out.println();
        }
        System.out.println("[INFO] Kendaraan Berhasil ditambahkan");
        System.out.println();
    }

    private static void tampilkanSemuaKendaraan() {
        if (daftarKendaraan.isEmpty()) {
            System.out.println("[INFO] Belum ada kendaraan terdaftar.");
            System.out.println();
            return;
        }
        System.out.println("\n=== DAFTAR KENDARAAN ===");
        int no = 1;
        for (Kendaraan k : daftarKendaraan) {
            System.out.print(no + ". ");
            k.tampilanInfo();
            no++;
        }
    }

    private static void sewaKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = scan.nextLine();

        try {
            Kendaraan target = cariKendaraan(kode);
            if (target == null) throw new KendaraanException("[ERROR] Kendaraan dengan kode tersebut tidak ditemukan.");
            if (!target.isTersedia()) throw new KendaraanException("[ERROR] Kendaraan sedang disewa dan tidak tersedia.");
            
            System.out.print("Masukkan lama sewa (hari): ");
            int hari = scan.nextInt();
            scan.nextLine();
            
            System.out.print("Apakah penyewa member VIP? (y/n): ");
            String isVIP = scan.nextLine();
            
            double totalBiaya = target.hitungBiaya(hari);
            if (isVIP.equalsIgnoreCase("y")) {
                totalBiaya *= 0.85;
                System.out.println("[INFO] Mendapatkan Diskon Member VIP 15%");
            }
            
            target.setTersedia(false);
            
            System.out.println("\n=== DETAIL TRANSAKSI ===");
            System.out.println("Kendaraan      : " + target.getNamaKendaraan());
            System.out.println("Durasi         : " + hari + " Hari");
            System.out.println("Total Biaya    : Rp" + totalBiaya);
            System.out.println("Status         : Berhasil Disewa");
            System.out.println();
            
        } catch (KendaraanException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void kembalikanKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = scan.nextLine();
        
        Kendaraan target = cariKendaraan(kode);
        if (target != null && !target.isTersedia()) {
            target.setTersedia(true);
            System.out.println("[INFO] Kendaraan " + target.getNamaKendaraan() + " berhasil dikembalikan. status: Tersedia.");
            System.out.println();
        } else if (target != null && target.isTersedia()) {
            System.out.println("[INFO] Kendaraan ini memang belum disewa.");
            System.out.println();
        } else {
            System.out.println("[INFO] Kendaraan tidak ditemukan.");
            System.out.println();
        }
    }

    private static Kendaraan cariKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                return k;
            }
        }
    return null;
    }
}
