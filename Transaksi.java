import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Transaksi {
    private String tanggal;
    private ArrayList<ItemTransaksi> items;
    private double totalHarga;
    
    // Constructor
    public Transaksi() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        this.tanggal = formatter.format(new Date());
        this.items = new ArrayList<>();
        this.totalHarga = 0;
    }
    
    // Getter dan Setter
    public String getTanggal() {
        return tanggal;
    }
    
    public ArrayList<ItemTransaksi> getItems() {
        return items;
    }
    
    public double getTotalHarga() {
        return totalHarga;
    }
    
    // Method untuk menambahkan item ke transaksi
    public void tambahItem(Produk p, int jumlah) {
        ItemTransaksi item = new ItemTransaksi(p, jumlah);
        items.add(item);
        hitungTotal(); // Otomatis menghitung total setelah menambah item
    }
    
    // Method untuk menghitung total harga
    public void hitungTotal() {
        totalHarga = 0;
        for (ItemTransaksi item : items) {
            totalHarga += item.getSubtotal();
        }
    }
    
    // Method untuk menampilkan nota
    public void tampilNota() {
        System.out.println("=================================================");
        System.out.println("       NOTA PEMBELIAN");
        System.out.println("     KANTIN KAMPUS POLINEMA");
        System.out.println("=================================================");
        System.out.println("Tanggal: " + tanggal);
        System.out.println("-------------------------------------------------");
        System.out.printf("%-5s %-15s %-8s %-5s %-10s\n", 
                         "No", "Produk", "Harga", "Qty", "Subtotal");
        System.out.println("-------------------------------------------------");
        
        int no = 1;
        for (ItemTransaksi item : items) {
            Produk p = item.getProduk();
            System.out.printf("%-5d %-15s %-8.0f %-5d %-10.0f\n", 
                            no++, 
                            p.getNamaProduk(), 
                            p.getHarga(), 
                            item.getJumlah(), 
                            item.getSubtotal());
        }
        
        System.out.println("--------------------------------------------------");
        System.out.printf("%-33s %-10.0f\n", "TOTAL:", totalHarga);
        System.out.println("==================================================");
        System.out.println("Terima kasih atas kunjungan Anda!");
        System.out.println("==================================================");
    }
}