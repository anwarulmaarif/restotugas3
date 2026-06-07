package restotugas3;

import java.io.*;
import java.util.ArrayList;

/**
 * Kelas Menu untuk mengelola koleksi MenuItem menggunakan ArrayList.
 * Menangani Operasi File (I/O) database menu restoran.
 */
public class Menu {
    private ArrayList<MenuItem> listMenu = new ArrayList<>();
    private final String FILE_DATABASE = "daftar_menu.txt";

    public ArrayList<MenuItem> getListMenu() {
        return listMenu;
    }

    // Menambah item baru ke dalam memori list
    public void tambahItem(MenuItem item) {
        listMenu.add(item);
    }

    /**
     * MENAMPILKAN MENU MENGGUNAKAN POLIMORFISME
     * Looping mengeksekusi metode .tampilMenu() tanpa peduli objek di dalamnya
     * apakah Makanan, Minuman, atau Diskon. Java akan mendeteksinya secara
     * otomatis.
     */
    public void cetakMenuKeLayar() {
        if (listMenu.isEmpty()) {
            System.out.println("[Sistem] Daftar menu kosong! Silakan isi data terlebih dahulu.");
            return;
        }
        System.out.println("\n=======================================================");
        System.out.println("               DAFTAR MENU MASTER RESTORAN             ");
        System.out.println("=======================================================");
        for (int i = 0; i < listMenu.size(); i++) {
            System.out.print((i + 1) + ".");
            listMenu.get(i).tampilMenu(); // BUKTI POLIMORFISME JALAN DI SINI
        }
        System.out.println("=======================================================");
    }

    /**
     * OPERASI FILE: Menyimpan daftar menu terdaftar ke file teks
     */
    public void simpanKeFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_DATABASE))) {
            for (MenuItem item : listMenu) {
                if (item instanceof Makanan) {
                    Makanan m = (Makanan) item;
                    writer.println("MAKANAN;" + m.getNama() + ";" + m.getHarga() + ";" + m.getJenisMakanan());
                } else if (item instanceof Minuman) {
                    Minuman mn = (Minuman) item;
                    writer.println("MINUMAN;" + mn.getNama() + ";" + mn.getHarga() + ";" + mn.getJenisMinuman());
                } else if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.println("DISKON;" + d.getNama() + ";" + d.getBesarDiskon());
                }
            }
        } catch (IOException e) {
            System.out.println("[Error] Gagal menulis basis data menu ke file: " + e.getMessage());
        }
    }

    /**
     * OPERASI FILE: Memuat data menu dari file teks saat aplikasi dinyalakan
     */
    public void muatDariFile() {
        listMenu.clear();
        File file = new File(FILE_DATABASE);
        if (!file.exists()) {
            // Jika file teks belum ada, kita berikan data default bawaan tugas
            isiMenuDefault();
            simpanKeFile();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                String[] token = baris.split(";");
                if (token.length < 3)
                    continue;

                String kategori = token[0];
                String nama = token[1];

                if (kategori.equals("MAKANAN") && token.length >= 4) {
                    double harga = Double.parseDouble(token[2]);
                    listMenu.add(new Makanan(nama, harga, token[3]));
                } else if (kategori.equals("MINUMAN") && token.length >= 4) {
                    double harga = Double.parseDouble(token[2]);
                    listMenu.add(new Minuman(nama, harga, token[3]));
                } else if (kategori.equals("DISKON") && token.length >= 3) {
                    double besarDiskon = Double.parseDouble(token[2]);
                    listMenu.add(new Diskon(nama, besarDiskon));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("[Error] Gagal membaca data file master menu: " + e.getMessage());
        }
    }

    private void isiMenuDefault() {
        listMenu.add(new Makanan("Nasi Goreng Kampung", 22000, "Goreng"));
        listMenu.add(new Makanan("Mie Jowo Rebus", 18000, "Kuah"));
        listMenu.add(new Makanan("Ayam Bakar Madu", 28000, "Bakar"));
        listMenu.add(new Makanan("Soto Ayam Lamongan", 20000, "Kuah"));

        listMenu.add(new Minuman("Es Teh Manis Jumbo", 5000, "Dingin"));
        listMenu.add(new Minuman("Wedang Ronde Hangat", 10000, "Hangat"));
        listMenu.add(new Minuman("Jus Alpukat Mentega", 15000, "Dingin"));
        listMenu.add(new Minuman("Kopi Hitam Tubruk", 7000, "Hangat"));

        listMenu.add(new Diskon("Promo Grand Opening", 5000));
    }
}