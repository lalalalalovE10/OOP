package com.mycompany.closetta.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class FashionItem implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int TAHUN_MINIMAL = 1900;
    public static final int TAHUN_MAKSIMAL = 2026;
    private static final int PANJANG_MINIMAL_NAMA = 2;

    protected String nama;
    protected String brand;
    protected String warna;
    protected int tahunProduksi;
    protected String kategori = "Casual";
    protected LocalDate tanggalMasuk;
    protected boolean tersedia = true;

    public FashionItem(String nama, String brand, String warna, int tahunProduksi) {
        if (nama == null || nama.isBlank() || nama.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama item minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand tidak boleh kosong.");
        }
        if (warna == null || warna.isBlank()) {
            throw new IllegalArgumentException("Warna tidak boleh kosong.");
        }
        if (tahunProduksi < TAHUN_MINIMAL || tahunProduksi > TAHUN_MAKSIMAL) {
            throw new IllegalArgumentException(
                "Tahun produksi harus antara " + TAHUN_MINIMAL + " hingga " + TAHUN_MAKSIMAL + "."
            );
        }
        this.nama = nama.trim();
        this.brand = brand.trim();
        this.warna = warna.trim();
        this.tahunProduksi = tahunProduksi;
    }

    public String getNama() { return nama; }
    public String getBrand() { return brand; }
    public String getWarna() { return warna; }
    public int getTahunProduksi() { return tahunProduksi; }
    public String getKategori() { return (kategori == null || kategori.isBlank()) ? "Casual" : kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDate tanggalMasuk) { this.tanggalMasuk = tanggalMasuk; }
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    public abstract String getDetailAtributKhusus();

    public String getInfoTeks() {
        return String.format("%s | Brand: %s | Warna: %s | Tahun: %d | %s",
            nama, brand, warna, tahunProduksi, getDetailAtributKhusus());
    }

    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = tersedia ? "Tersedia" : "Sedang Dipinjam / Dipakai";
        return getInfoTeks()
            + "\nKategori      : " + getKategori()
            + "\nTanggal Masuk : " + tgl
            + "\nStatus        : " + status;
    }
}
