package restotugas3;

import java.util.Scanner;

/**
 * Kelas Driver Utama Aplikasi Restoran V3 Berbasis OOP Lengkap.
 * 
 * 
 * Dilengkapi validasi EXCEPTION HANDLING (try-catch) pada akses indeks array
 * menu.
 */
public class Main {
    private static Menu pengelolaMenu = new Menu();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // OPERASI FILE: Memuat database menu terdaftar saat aplikasi pertama dibuka
        pengelolaMenu.muatDariFile();

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n=======================================================");
            System.out.println("       SISTEM MANAJEMEN RESTORAN BERBASIS OOP V3       ");
            System.out.println("=======================================================");
            System.out.println("1. Tampilkan Daftar Menu Restoran");
            System.out.println("2. Terima Pesanan Pelanggan (Kasir)");
            System.out.println("3. Manajemen Pengelolaan Menu (Pemilik Resto)");
            System.out.println("4. Keluar Aplikasi");
            System.out.print("Pilih Menu Utama (1-4): ");

            String pilihan = input.nextLine().trim();
            switch (pilihan) {
                case "1":
                    pengelolaMenu.cetakMenuKeLayar();
                    break;
                case "2":
                    prosesMenuPemesanan();
                    break;
                case "3":
                    prosesMenuPemilik();
                    break;
                case "4":
                    System.out.println("[Sistem] Keluar aplikasi. Semua perubahan menu telah diamankan.");
                    berjalan = false;
                    break;
                default:
                    System.out.println("[Peringatan] Opsi salah! Masukkan angka antara 1 sampai 4.");
            }
        }
    }

    /**
     * MODUL KASIR: Proses Pemesanan Pelanggan.
     * Menerapkan EXCEPTION HANDLING saat mengakses indeks menu yang tidak tersedia.
     */
    private static void prosesMenuPemesanan() {
        Pesanan pesananAktif = new Pesanan();

        while (true) {
            pengelolaMenu.cetakMenuKeLayar();
            System.out.println("Ketik 'selesai' untuk menyudahi transaksi belanja.");
            System.out.print("Masukkan nomor item menu yang ingin dipesan: ");
            String inputUser = input.nextLine().trim();

            if (inputUser.equalsIgnoreCase("selesai")) {
                break;
            }

            try {
                int nomorUrut = Integer.parseInt(inputUser);

                // EXCEPTION HANDLING HANDMADE (Sesuai Syarat Kasus Penilaian Tutor)
                // Jika user menginput angka di luar jangkauan ArrayList menu
                if (nomorUrut < 1 || nomorUrut > pengelolaMenu.getListMenu().size()) {
                    //
                    // Memicu IndexOutOfBoundsException secara sengaja untuk ditangkap catch di
                    // bawah
                    throw new IndexOutOfBoundsException("Nomor menu '" + nomorUrut + "' tidak terdaftar di sistem!");
                }

                MenuItem itemTerpilih = pengelolaMenu.getListMenu().get(nomorUrut - 1);

                System.out.print("Masukkan kuantitas/jumlah item: ");
                int qty = Integer.parseInt(input.nextLine().trim());
                if (qty <= 0) {
                    System.out.println("[Peringatan] Jumlah porsi minimal 1! Pilihan dibatalkan.");
                    continue;
                }

                // Masukkan ke objek pesanan aktif
                pesananAktif.tambahKeKeranjang(itemTerpilih, qty);
                System.out.println(
                        "-> Berhasil menambahkan " + qty + " x [" + itemTerpilih.getNama() + "] ke keranjang.");

            } catch (NumberFormatException e) {
                System.out.println("[Error] Format salah! Mohon input nomor angka indeks menu atau kata 'selesai'.");
            } catch (IndexOutOfBoundsException e) {
                // MENANGKAP EXCEPTION ITEM TIDAK ADA (Indikator Utama Penilaian Tugas 3)
                System.out.println("[EXCEPTION DETECTED] Terjadi Kesalahan Akses!");
                System.out.println("Pesan Error: " + e.getMessage());
                System.out.println("Solusi: Mohon pilih nomor menu yang benar-benar tercantum di layar.");
            }
        }

        // Jika keranjang ada isinya, eksekusi cetak nota belanja dan tulis ke file
        if (!pesananAktif.apakahKosong()) {
            pesananAktif.prosesDanCetakStruk();
        } else {
            System.out.println("[Sistem] Transaksi dibatalkan karena tidak ada item yang dipesan.");
        }
    }

    /**
     * MODUL ADMIN: Navigasi Pengelolaan Pemilik Restoran.
     */
    private static void prosesMenuPemilik() {
        boolean diMenuAdmin = true;
        while (diMenuAdmin) {
            System.out.println("\n-------------------------------------------------------");
            System.out.println("             PANEL ADMIN PENGELOLAAN MENU              ");
            System.out.println("-------------------------------------------------------");
            System.out.println("1. Daftarkan Menu Makanan Baru");
            System.out.println("2. Daftarkan Menu Minuman Baru");
            System.out.println("3. Daftarkan Voucher Diskon Baru");
            System.out.println("4. Kembali ke Menu Parent Utama");
            System.out.print("Pilih Aksi Pengelolaan (1-4): ");

            String pilihan = input.nextLine().trim();
            switch (pilihan) {
                case "1":
                    tambahMakanan();
                    break;
                case "2":
                    tambahMinuman();
                    break;
                case "3":
                    tambahDiskon();
                    break;
                case "4":
                    diMenuAdmin = false; // Navigasi Back ke Parent Utama
                    break;
                default:
                    System.out.println("[Peringatan] Pilihan salah! Masukkan nomor 1 sampai 4.");
            }
        }
    }

    private static void tambahMakanan() {
        System.out.println("\n--- Tambah Makanan Baru (Ketik 'cancel' untuk batal) ---");
        System.out.print("Nama Makanan  : ");
        String nama = input.nextLine().trim();
        if (nama.equalsIgnoreCase("cancel"))
            return;

        double harga = AmbilInputHarga();
        if (harga == -1)
            return;

        System.out.print("Jenis Makanan (Contoh: Kuah/Goreng/Bakar): ");
        String jenis = input.nextLine().trim();
        if (jenis.equalsIgnoreCase("cancel"))
            return;

        // Tambah Objek Makanan Baru (Polimorfisme bekerja)
        pengelolaMenu.tambahItem(new Makanan(nama, harga, jenis));
        pengelolaMenu.simpanKeFile(); // OPERASI FILE: Langsung amankan ke file txt
        System.out.println("-> Sukses: Menu Makanan berhasil disimpan secara permanen.");
    }

    private static void tambahMinuman() {
        System.out.println("\n--- Tambah Minuman Baru (Ketik 'cancel' untuk batal) ---");
        System.out.print("Nama Minuman  : ");
        String nama = input.nextLine().trim();
        if (nama.equalsIgnoreCase("cancel"))
            return;

        double harga = AmbilInputHarga();
        if (harga == -1)
            return;

        System.out.print("Penyajian Minuman (Contoh: Dingin/Hangat): ");
        String penyajian = input.nextLine().trim();
        if (penyajian.equalsIgnoreCase("cancel"))
            return;

        // Tambah Objek Minuman Baru
        pengelolaMenu.tambahItem(new Minuman(nama, harga, penyajian));
        pengelolaMenu.simpanKeFile(); // OPERASI FILE
        System.out.println("-> Sukses: Menu Minuman berhasil disimpan secara permanen.");
    }

    private static void tambahDiskon() {
        System.out.println("\n--- Tambah Voucher Diskon Baru (Ketik 'cancel' untuk batal) ---");
        System.out.print("Nama Voucher Diskon : ");
        String nama = input.nextLine().trim();
        if (nama.equalsIgnoreCase("cancel"))
            return;

        double besarPotongan = 0;
        while (true) {
            System.out.print("Besar Potongan Tunai : Rp ");
            String strPotongan = input.nextLine().trim();
            if (strPotongan.equalsIgnoreCase("cancel"))
                return;
            try {
                besarPotongan = Double.parseDouble(strPotongan);
                if (besarPotongan <= 0)
                    throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("[Error] Besaran potongan harus berupa nominal angka positif!");
            }
        }

        // Tambah Objek Diskon Baru ke list MenuItem
        pengelolaMenu.tambahItem(new Diskon(nama, besarPotongan));
        pengelolaMenu.simpanKeFile(); // OPERASI FILE
        System.out.println("-> Sukses: Item Voucher Diskon berhasil diaktifkan secara permanen.");
    }

    private static double AmbilInputHarga() {
        while (true) {
            System.out.print("Harga Menu    : Rp ");
            String strHarga = input.nextLine().trim();
            if (strHarga.equalsIgnoreCase("cancel"))
                return -1;
            try {
                double harga = Double.parseDouble(strHarga);
                if (harga < 0)
                    throw new NumberFormatException();
                return harga;
            } catch (NumberFormatException e) {
                System.out.println("[Error] Harga wajib diisi berupa angka bilangan positif!");
            }
        }
    }
}