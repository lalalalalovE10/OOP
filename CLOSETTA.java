
package com.mycompany.closetta;

import java.util.Scanner;

public class CLOSETTA {

    private static final Scanner input = new Scanner(System.in);
    private static final closettasystem system = new closettasystem();
    private static final WardrobeTransaction transaksi =
            new WardrobeTransaction();

    public static void main(String[] args) {
        if (!system.muatDataDariFile()) {
            System.out.println(
                    "\nMenyiapkan data awal CLOSETTA...");
            isiDataAwal();
            system.simpanDataKeFile();
        }

        int pilihan;

        do {
            tampilkanMenu();
            pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    system.tampilkanInfoRuang();
                    break;

                case 2:
                    system.lihatSemuaItem();
                    break;

                case 3:
                    tambahItem();
                    break;

                case 4:
                    cariItem();
                    break;

                case 5:
                    menuAnggota();
                    break;

                case 6:
                    jalankanTransaksi();
                    break;

                case 7:
                    system.simpanDataKeFile();
                    break;

                case 8:
                    system.muatDataDariFile();
                    break;

                case 9:
                    system.bacaLogAktivitas();
                    break;

                case 10:
                    system.simpanDataKeFile();

                    System.out.println(
                            "\nTerima kasih telah menggunakan CLOSETTA!");
                    System.out.println(
                            "Total item tersimpan: "
                            + system.getJumlahItem());
                    break;

                default:
                    System.out.println(
                            "Pilihan tidak valid. Pilih angka 1-10.");
            }

        } while (pilihan != 10);

        input.close();
    }

    private static void tampilkanMenu() {
        System.out.println(
                "\n========================================");
        System.out.println(
                "           CLOSETTA WARDROBE");
        System.out.println(
                "       Every piece has its place.");
        System.out.println(
                "========================================");
        System.out.println(
                "1. Informasi Ruang Wardrobe (Composition)");
        System.out.println(
                "2. Lihat Semua Item (Aggregation)");
        System.out.println(
                "3. Tambah Item");
        System.out.println(
                "4. Cari Item");
        System.out.println(
                "5. Kelola Anggota (Aggregation)");
        System.out.println(
                "6. Simulasi Transaksi (Association)");
        System.out.println(
                "7. Simpan Data (Serialization)");
        System.out.println(
                "8. Muat Data (Deserialization)");
        System.out.println(
                "9. Lihat Log Aktivitas (.txt)");
        System.out.println(
                "10. Keluar");
    }

    private static int bacaAngka(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();

            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Input harus berupa angka. Coba lagi.");
            }
        }
    }

    private static String bacaTeks(String pesan) {
        System.out.print(pesan);
        return input.nextLine().trim();
    }

    private static void isiDataAwal() {
        system.tambahItem(new Clothing(
                "C001", "Kemeja Putih", "Uniqlo",
                "Putih", "Kemeja", "M"));

        system.tambahItem(new Clothing(
                "C002", "Cardigan", "H&M",
                "Cream", "Outerwear", "L"));

        system.tambahItem(new Accessory(
                "A001", "Jam Tangan", "Casio",
                "Hitam", "Jam", "Stainless Steel"));

        system.tambahItem(new Bag(
                "B001", "Tote Bag", "Studio",
                "Cream", "Tote Bag", "Kanvas"));

        system.tambahAnggota(
                new closettamember("AG001", "Davina"));

        system.tambahAnggota(
                new closettamember("AG002", "Anggota Dua"));

        system.tambahAnggota(
                new closettamember("AG003", "Anggota Tiga"));
    }

    private static void tambahItem() {
        System.out.println("\n--- Tambah Item ---");
        System.out.println("1. Clothing");
        System.out.println("2. Accessory");
        System.out.println("3. Bag");

        int jenis = bacaAngka("Pilih jenis item: ");

        if (jenis < 1 || jenis > 3) {
            System.out.println("Jenis item tidak valid.");
            return;
        }

        String id = bacaTeks("ID item: ");

        if (system.cariItemById(id) != null) {
            System.out.println(
                    "ID item sudah digunakan. Gunakan ID lain.");
            return;
        }

        String nama = bacaTeks("Nama item: ");
        String brand = bacaTeks("Brand: ");
        String warna = bacaTeks("Warna: ");

        FashionItem item;

        switch (jenis) {
            case 1:
                String jenisPakaian =
                        bacaTeks("Jenis pakaian: ");
                String ukuran =
                        bacaTeks("Ukuran: ");

                item = new Clothing(
                        id, nama, brand, warna,
                        jenisPakaian, ukuran);
                break;

            case 2:
                String jenisAksesori =
                        bacaTeks("Jenis aksesori: ");
                String materialAksesori =
                        bacaTeks("Material: ");

                item = new Accessory(
                        id, nama, brand, warna,
                        jenisAksesori, materialAksesori);
                break;

            default:
                String jenisTas =
                        bacaTeks("Jenis tas: ");
                String materialTas =
                        bacaTeks("Material: ");

                item = new Bag(
                        id, nama, brand, warna,
                        jenisTas, materialTas);
                break;
        }

        system.tambahItem(item);
    }

    private static void cariItem() {
        System.out.println("\n--- Cari Item ---");

        String kataKunci =
                bacaTeks("Masukkan ID atau nama item: ");

        FashionItem item = system.cariItem(kataKunci);

        if (item == null) {
            System.out.println(
                    "Item \"" + kataKunci
                    + "\" tidak ditemukan.");
        } else {
            System.out.println("Item ditemukan:");
            item.tampilkanInfo();
        }
    }

    private static void menuAnggota() {
        int pilihan;

        do {
            System.out.println("\n--- Kelola Anggota ---");
            System.out.println("1. Tambah anggota");
            System.out.println("2. Cari anggota");
            System.out.println("3. Tampilkan semua anggota");
            System.out.println("4. Kembali ke menu utama");

            pilihan = bacaAngka("Pilih menu anggota: ");

            switch (pilihan) {
                case 1:
                    String id = bacaTeks("ID anggota: ");

                    if (system.cariAnggota(id) != null) {
                        System.out.println(
                                "ID anggota sudah terdaftar.");
                        break;
                    }

                    String nama = bacaTeks("Nama anggota: ");

                    system.tambahAnggota(
                            new closettamember(id, nama));
                    break;

                case 2:
                    String idCari =
                            bacaTeks("Masukkan ID anggota: ");

                    closettamember anggota =
                            system.cariAnggota(idCari);

                    if (anggota == null) {
                        System.out.println(
                                "Anggota dengan ID " + idCari
                                + " tidak ditemukan.");
                    } else {
                        anggota.tampilkanInfo();
                    }
                    break;

                case 3:
                    system.lihatSemuaAnggota();
                    break;

                case 4:
                    System.out.println(
                            "Kembali ke menu utama.");
                    break;

                default:
                    System.out.println(
                            "Pilihan tidak valid.");
            }

        } while (pilihan != 4);
    }

    private static void jalankanTransaksi() {
        System.out.println(
                "\n--- Simulasi Transaksi CLOSETTA ---");

        system.lihatSemuaAnggota();

        String idAnggota =
                bacaTeks("Masukkan ID anggota: ");

        closettamember anggota =
                system.cariAnggota(idAnggota);

        if (anggota == null) {
            System.out.println(
                    "Transaksi dibatalkan: anggota tidak ditemukan.");
            return;
        }

        system.lihatSemuaItem();

        String idItem =
                bacaTeks("Masukkan ID item yang dipilih: ");

        FashionItem item =
                system.cariItemById(idItem);

        if (item == null) {
            System.out.println(
                    "Transaksi dibatalkan: item tidak ditemukan.");
            return;
        }

        transaksi.prosesInteraksi(anggota, item);

        system.catatLogAktivitas(
                "Transaksi berhasil: Anggota "
                + anggota.getId() + " (" + anggota.getNama()
                + ") memilih item "
                + item.getId() + " (" + item.getNama() + ")");
    }
}