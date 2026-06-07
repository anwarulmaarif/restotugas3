package restotugas3;

/**
 * Kelas Abstrak MenuItem sebagai fondasi utama (Superclass) semua item di
 * restoran.
 * Menerapkan prinsip ABSTRAKSI dan ENKAPSULASI.
 */
public abstract class MenuItem {
    // Enkapsulasi: Menggunakan hak akses protected agar hanya bisa diakses kelas
    // turunan
    protected String nama;
    protected double harga;
    protected String kategori;

    // Konstruktor utama
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // GETTER (Enkapsulasi) untuk mengakses properti dari luar kelas
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    // SETTER (Enkapsulasi) jika sewaktu-waktu harga ingin diubah pemilik
    public void setHarga(double harga) {
        this.harga = harga;
    }

    /**
     * Metode Abstrak yang WAJIB diimplementasikan oleh setiap subclass.
     * Menjadi dasar pemenuhan konsep POLYMORPHISM.
     */
    public abstract void tampilMenu();
}