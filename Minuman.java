package restotugas3;

/**
 * Kelas Minuman turunan dari MenuItem.
 * Menerapkan INHERITANCE dan POLYMORPHISM.
 */
public class Minuman extends MenuItem {
    private String jenisMinuman; // Atribut khusus tambahan

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    // Polimorfisme: Meng-override method tampilMenu dengan gaya khusus Minuman
    @Override
    public void tampilMenu() {
        System.out.printf("  %-25s | Rp %,-10.0f | Penyajian: %s\n", nama, harga, jenisMinuman);
    }
}