package com.mycompany.closetta;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class FashionItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String nama;
    private String brand;
    private String warna;
    private int tahunBeli = 2025;
    private String kategori = "Casual";
    private LocalDate tanggalMasuk;
    private String catatan = "-";
    private boolean tersedia = true;
    private int rating = 0;

    public static int totalItemBerhasilDibuat = 0;

    public FashionItem(String id, String nama, String brand, String warna) {
        this(id, nama, brand, warna, 2025);
    }

    public FashionItem(String id, String nama, String brand, String warna, int tahunBeli) {
        if (tahunBeli < 1900 || tahunBeli > 2026) {
            throw new IllegalArgumentException("Tahun item harus berada di antara 1900 dan 2026!");
        }
        this.setId(id);
        this.setNama(nama);
        this.setBrand(brand);
        this.setWarna(warna);
        this.tahunBeli = tahunBeli;
        totalItemBerhasilDibuat++;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id.trim();
        } else {
            System.out.println("ID tidak boleh kosong!");
        }
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama.trim();
        } else {
            System.out.println("Nama item tidak boleh kosong!");
        }
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String brand) {
        if (brand != null && !brand.trim().isEmpty()) {
            this.brand = brand.trim();
        } else {
            System.out.println("Brand tidak boleh kosong!");
        }
    }

    public String getWarna() {
        return this.warna;
    }

    public void setWarna(String warna) {
        if (warna != null && !warna.trim().isEmpty()) {
            this.warna = warna.trim();
        } else {
            System.out.println("Warna tidak boleh kosong!");
        }
    }

    public int getTahunBeli() {
        return tahunBeli;
    }

    public String getKategori() {
        return (kategori == null) ? "Casual" : kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = (kategori == null || kategori.trim().isEmpty()) ? "Casual" : kategori.trim();
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getCatatan() {
        return (catatan == null || catatan.trim().isEmpty()) ? "-" : catatan.trim();
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public int getRating() {
        return rating;
    }

    public void beriRating(int bintang) {
        if (bintang < 1 || bintang > 5) {
            throw new IllegalArgumentException("Rating harus bernilai 1 sampai 5.");
        }
        this.rating = bintang;
    }

    public void tampilkanInfo() {
        System.out.printf(
            "[FASHION ITEM] ID: %-8s | Nama: %-18s | Brand: %-15s | Warna: %-10s%n",
            this.id, this.nama, this.brand, this.warna
        );
    }

    public String getInfoTeks() {
        return String.format(
            "[ITEM] ID: %s | Nama: %s | Brand: %s | Warna: %s",
            this.id, this.nama, this.brand, this.warna
        );
    }

    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = tersedia ? "Tersedia untuk dipakai" : "Sedang dipakai / Tidak tersedia";
        String teksRating = (rating > 0) ? rating + "/5 bintang" : "Belum diberi rating";
        return getInfoTeks()
                + "\nTahun         : " + tahunBeli
                + "\nKategori      : " + getKategori()
                + "\nTanggal Masuk: " + tgl
                + "\nStatus        : " + status
                + "\nRating        : " + teksRating
                + "\nCatatan       : " + getCatatan();
    }

    public abstract void gunakanItem();
}