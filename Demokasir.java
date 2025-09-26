public class Demokasir {
    public static void main(String[] args) {
        // Membuat 3 produk
        Produk produk1 = new Produk("M001", "Nasi Goreng", 15000);
        Produk produk2 = new Produk("M002", "Es Teh Manis", 5000);
        Produk produk3 = new Produk("M003", "Gado-gado", 12000);
        
        // Membuat transaksi
        Transaksi transaksi = new Transaksi();
        
        // Menambahkan item ke transaksi (minimal 2 item)
        transaksi.tambahItem(produk1, 2); 
        transaksi.tambahItem(produk2, 3); 
        transaksi.tambahItem(produk3, 1); 
        
        // Menampilkan nota pembelian
        transaksi.tampilNota();
    }
}