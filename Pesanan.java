package restotugas3;

import java.io.*;
import java.util.ArrayList;

/**
 * Kelas Pesanan untuk mengelola item-item yang dibeli oleh pelanggan.
 * Menangani kalkulasi total biaya, integrasi item diskon, dan operasi I/O File
 * untuk mengekspor bukti struk pembayaran ke file eksternal.
 */
public class Pesanan {
    // Enkapsulasi: Membatasi akses ArrayList pesanan menggunakan private
    private ArrayList<MenuItem> keranjangItem = new ArrayList<>();
    private ArrayList<Integer> keranjangJumlah = new ArrayList<>();
    private final String FILE_STRUK = "struk_pesanan.txt";

    public ArrayList<MenuItem> getKeranjangItem() {
        return keranjangItem;
    }

    public ArrayList<Integer> getKeranjangJumlah() {
        return keranjangJumlah;
    }

    /**
     * Memasukkan item yang dipilih ke dalam keranjang belanja belanjaan.
     */
    public void tambahKeKeranjang(MenuItem item, int jumlah) {
        keranjangItem.add(item);
        keranjangJumlah.add(jumlah);
    }

    public boolean apakahKosong() {
        return keranjangItem.isEmpty();
    }

    /**
     * OPERASI LOGIKA & FILE: Melakukan kalkulasi total, diskon khusus, pajak,
     * biaya pelayanan, mencetak struk ke layar, serta menulis struk ke file teks.
     */
    public void prosesDanCetakStruk() {
        double subtotalBelanja = 0;
        double totalPotonganDiskonMenu = 0; // Menampung potongan dari objek kelas 'Diskon'

        // 1. Hitung total dasar belanja item (Makanan & Minuman) dan kalkulasi item
        // Diskon resmi
        for (int i = 0; i < keranjangItem.size(); i++) {
            MenuItem item = keranjangItem.get(i);
            int qty = keranjangJumlah.get(i);

            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                // Item diskon bertindak sebagai pengurang bilyet (dikali jumlah pemicu diskon)
                totalPotonganDiskonMenu += d.getBesarDiskon() * qty;
            } else {
                subtotalBelanja += item.getHarga() * qty;
            }
        }

        // 2. Evaluasi Potongan Promo Mandiri Berdasarkan Total Biaya (Sesuai Aturan
        // Tugas 2)
        double diskonUmum10Persen = 0;
        if (subtotalBelanja > 100000) {
            diskonUmum10Persen = 0.10 * subtotalBelanja;
        }

        // 3. Kalkulasi Komponen Biaya Akhir Restoran
        double subtotalSetelahDiskon = subtotalBelanja - totalPotonganDiskonMenu - diskonUmum10Persen;
        if (subtotalSetelahDiskon < 0)
            subtotalSetelahDiskon = 0; // Proteksi nilai negatif

        double pajak = 0.10 * subtotalSetelahDiskon;
        double biayaPelayanan = 20000;
        double totalAkhirBayar = subtotalSetelahDiskon + pajak + biayaPelayanan;

        // 4. STRATEGI DOUBLE-OUTPUT (Cetak ke Layar Terminal DAN Tulis ke File teks
        // sekaligus)
        // Kita gunakan StringWriter untuk mengumpulkan teks struk terlebih dahulu
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);

        pw.println("=======================================================");
        pw.println("                STRUK PEMBAYARAN RESTORAN              ");
        pw.println("=======================================================");

        for (int i = 0; i < keranjangItem.size(); i++) {
            MenuItem item = keranjangItem.get(i);
            int qty = keranjangJumlah.get(i);

            if (item instanceof Diskon) {
                pw.printf(" * PROMO: %-20s (x%d) | -Rp %,.0f\n", item.getNama(), qty,
                        ((Diskon) item).getBesarDiskon() * qty);
            } else {
                String namaMenu = item.getNama();
                String infoQty = String.format("x%d", qty);
                String infoHarga = String.format("Rp %,.0f", item.getHarga() * qty);

                // Text-wrapping jika nama makanan/minuman terlalu panjang
                if (namaMenu.length() > 22) {
                    pw.printf("  %-22s\n", namaMenu.substring(0, 22));
                    pw.printf("  %-22s %5s %18s\n", " " + namaMenu.substring(22), infoQty, infoHarga);
                } else {
                    pw.printf("  %-22s %5s %18s\n", namaMenu, infoQty, infoHarga);
                }
            }
        }

        pw.println("-------------------------------------------------------");
        pw.printf("  %-30s : Rp %,15.0f\n", "Total Biaya Item", subtotalBelanja);

        if (totalPotonganDiskonMenu > 0) {
            pw.printf("  %-30s : -Rp %,14.0f\n", "Potongan Menu Diskon", totalPotonganDiskonMenu);
        }
        if (diskonUmum10Persen > 0) {
            pw.printf("  %-30s : -Rp %,14.0f\n", "Diskon Member Resto (10%)", diskonUmum10Persen);
        }
        if (totalPotonganDiskonMenu > 0 || diskonUmum10Persen > 0) {
            pw.printf("  %-30s : Rp %,15.0f\n", "Total Setelah Diskon", subtotalSetelahDiskon);
        }

        pw.printf("  %-30s : Rp %,15.0f\n", "Pajak Restoran (10%)", pajak);
        pw.printf("  %-30s : Rp %,15.0f\n", "Biaya Pelayanan", biayaPelayanan);
        pw.println("-------------------------------------------------------");
        pw.printf("  %-30s : Rp %,15.0f\n", "TOTAL AKHIR TAGIHAN", totalAkhirBayar);
        pw.println("=======================================================");

        // Pindahkan isi StringWriter ke String utama
        String isiStruk = sw.toString();

        // OUTPUT 1: Tampilkan ke layar monitor CLI Debian Anda
        System.out.print(isiStruk);

        // OUTPUT 2: OPERASI FILE - Ekspor teks struk tersebut menjadi file
        // 'struk_pesanan.txt'
        try (FileWriter fw = new FileWriter(FILE_STRUK)) {
            fw.write(isiStruk);
            System.out.println("[Sistem] Bukti struk berhasil diekspor ke file '" + FILE_STRUK + "'");
        } catch (IOException e) {
            System.out.println("[Error] Gagal mengekspor berkas struk teks: " + e.getMessage());
        }
    }
}