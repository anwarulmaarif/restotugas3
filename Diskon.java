package restotugas3;

/**
 * Kelas Diskon turunan dari MenuItem.
 * Digunakan jika restoran mendaftarkan item promo potongan harga terstruktur.
 */
public class Diskon extends MenuItem {
    private double besarDiskon; // Atribut nominal potongan, misal: 5000

    public Diskon(String nama, double besarDiskon) {
        // Diskon diberi harga 0 karena dia mengurangi bilyet transaksi, berkategori
        // "Promo"
        super(nama, 0, "Promo");
        this.besarDiskon = besarDiskon;
    }

    public double getBesarDiskon() {
        return besarDiskon;
    }

    // Polimorfisme: Meng-override method tampilMenu khusus item diskon promosional
    @Override
    public void tampilMenu() {
        System.out.printf("  %-25s | Potongan Langsung: -Rp %,.0f\n", nama, besarDiskon);
    }
}