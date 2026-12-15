package com.mycompany.closetta.model;

public class Clothing extends FashionItem implements DapatDipadukan, DapatDirawat {
    private static final long serialVersionUID = 1L;
    private String ukuran;

    public Clothing(String nama, String brand, String warna, int tahunProduksi, String ukuran) {
        super(nama, brand, warna, tahunProduksi);
        if (ukuran == null || ukuran.isBlank()) {
            throw new IllegalArgumentException("Ukuran pakaian (size) tidak boleh kosong.");
        }
        this.ukuran = ukuran.trim().toUpperCase();
    }

    public String getUkuran() { return ukuran; }

    @Override
    public String getDetailAtributKhusus() {
        return "[Clothing] Size: " + ukuran;
    }

    @Override
    public boolean cocokDipadukanDengan(FashionItem itemLain) {
        return itemLain != null && !this.warna.equalsIgnoreCase(itemLain.getWarna());
    }

    @Override
    public String instruksiPerawatan() {
        return "Cuci terpisah dengan suhu air normal, setrika suhu sedang.";
    }
}
