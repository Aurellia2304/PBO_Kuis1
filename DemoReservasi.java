import java.time.LocalDate;

public class DemoReservasi {
    public static void main(String[] args) {

        Ruangan ruangan1 = new Ruangan();
        ruangan1.setKodeRuangan("R101");
        ruangan1.setNamaRuangan("Lab Komputer A");
        ruangan1.setKapasitas(30);
        ruangan1.setStatus("Tersedia");

        Mahasiswa mhs1 = new Mahasiswa("211011450001", "Budi Santoso");
        Mahasiswa mhs2 = new Mahasiswa("211011450002", "Siti Rahayu");
        Mahasiswa mhs3 = new Mahasiswa("211011450003", "Ahmad Fauzi");

        Reservasi reservasi1 = new Reservasi(
            LocalDate.of(2024, 3, 20), 
            3, 
            ruangan1 
        );

        reservasi1.tambahMahasiswa(mhs1);
        reservasi1.tambahMahasiswa(mhs2);
        reservasi1.tambahMahasiswa(mhs3);

        reservasi1.tampilReservasi();
        
        System.out.println("=== RESERVASI RAPAT KELAS ===");
        
        Ruangan ruangan2 = new Ruangan("R202", "Aula Utama", 100, "Tersedia");
        Mahasiswa mhs4 = new Mahasiswa("211011450004", "Dewi Lestari");
        Mahasiswa mhs5 = new Mahasiswa("211011450005", "Rizki Pratama");
        Mahasiswa mhs6 = new Mahasiswa("211011450006", "Maya Sari");
        
        Reservasi reservasi2 = new Reservasi(LocalDate.now().plusDays(2), 2, ruangan2);
        reservasi2.tambahMahasiswa(mhs4);
        reservasi2.tambahMahasiswa(mhs5);
        reservasi2.tambahMahasiswa(mhs6);
        
        reservasi2.tampilReservasi();
        
        System.out.println("=== RESERVASI STUDI KELOMPOK ===");
        
        Ruangan ruangan3 = new Ruangan("R305", "Ruang Diskusi B", 15, "Tersedia");
        Mahasiswa mhs7 = new Mahasiswa("211011450007", "Fajar Nugroho");
        Mahasiswa mhs8 = new Mahasiswa("211011450008", "Citra Dewi");
        
        Reservasi reservasi3 = new Reservasi(LocalDate.now().plusDays(5), 4, ruangan3);
        reservasi3.tambahMahasiswa(mhs7);
        reservasi3.tambahMahasiswa(mhs8);
        
        reservasi3.tampilReservasi();
    }
}