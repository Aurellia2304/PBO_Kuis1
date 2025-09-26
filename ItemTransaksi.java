public class ItemTransaksi {
    private Produk produk;
    private int jumlah;
    
    // Constructor
    public ItemTransaksi(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }
    
    // Getter dan Setter
    public Produk getProduk() {
        return produk;
    }
    
    public void setProduk(Produk produk) {
        this.produk = produk;
    }
    
    public int getJumlah() {
        return jumlah;
    }
    
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    
    // Method untuk menghitung subtotal item
    public double getSubtotal() {
        return produk.getHarga() * jumlah;
    }
}