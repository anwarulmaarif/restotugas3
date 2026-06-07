package restotugas3;

/**
 * Kelas Makanan turunan dari MenuItem.
 * Menerapkan INHERITANCE dan POLYMORPHISM.
 */
public class Makanan extends MenuItem {
    private String jenisMakanan; // Atribut khusus tambahan

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan"); // Memanggil konstruktor superclass
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    // Polimorfisme: Meng-override method tampilMenu dengan gaya khusus Makanan
    @Override
    public void tampilMenu() {
        System.out.printf("  %-25s | Rp %,-10.0f | Jenis: %s\n", nama, harga, jenisMakanan);
    }
}