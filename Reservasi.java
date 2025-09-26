import java.time.LocalDate;
import java.util.ArrayList;

public class Reservasi {
    private LocalDate tanggal;
    private int durasi;
    private Ruangan ruangan;
    private final ArrayList<Mahasiswa> daftarMahasiswa;

    public Reservasi(LocalDate tanggal, int durasi, Ruangan ruangan) {
        this.tanggal = tanggal;
        this.durasi = durasi;
        this.ruangan = ruangan;
        this.daftarMahasiswa = new ArrayList<>();
    }

    public LocalDate getTanggal() {
        return tanggal;
    }
    
    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }
    
    public int getDurasi() {
        return durasi;
    }
    
    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }
    
    public Ruangan getRuangan() {
        return ruangan;
    }
    
    public void setRuangan(Ruangan ruangan) {
        this.ruangan = ruangan;
    }
    
    public ArrayList<Mahasiswa> getDaftarMahasiswa() {
        return daftarMahasiswa;
    }

    public void tambahMahasiswa(Mahasiswa m) {
        daftarMahasiswa.add(m);
    }

    public void tampilReservasi() {
        System.out.println("=== DETAIL RESERVASI ===");
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Durasi: " + durasi + " jam");
        System.out.println("\n=== RUANGAN ===");
        System.out.println("Kode: " + ruangan.getKodeRuangan());
        System.out.println("Nama: " + ruangan.getNamaRuangan());
        System.out.println("Kapasitas: " + ruangan.getKapasitas() + " orang");
        System.out.println("Status: " + ruangan.getStatus());
        
        System.out.println("\n=== DAFTAR MAHASISWA ===");
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Belum ada mahasiswa yang terdaftar.");
        } else {
            for (int i = 0; i < daftarMahasiswa.size(); i++) {
                Mahasiswa m = daftarMahasiswa.get(i);
                System.out.println((i + 1) + ". " + m.getNim() + " - " + m.getNama());
            }
        }
        System.out.println("Total mahasiswa: " + daftarMahasiswa.size());
        System.out.println("========================\n");
    }
}