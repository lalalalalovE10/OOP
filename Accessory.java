package com.mycompany.closetta.model;

public class Accessory extends FashionItem implements DapatDirawat {
    private static final long serialVersionUID = 1L;
    private String material;

    public Accessory(String nama, String brand, String warna, int tahunProduksi, String material) {
        super(nama, brand, warna, tahunProduksi);
        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("Material aksesori tidak boleh kosong.");
        }
        this.material = material.trim();
    }

    public String getMaterial() { return material; }

    @Override
    public String getDetailAtributKhusus() {
        return "[Accessory] Material: " + material;
    }

    @Override
    public String instruksiPerawatan() {
        return "Lap dengan kain lembut kering dan simpan di pouch.";
    }
}
