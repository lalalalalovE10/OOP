package com.mycompany.closetta.model;

public class Bag extends FashionItem implements DapatDipadukan {
    private static final long serialVersionUID = 1L;
    private String tipeTas;

    public Bag(String nama, String brand, String warna, int tahunProduksi, String tipeTas) {
        super(nama, brand, warna, tahunProduksi);
        if (tipeTas == null || tipeTas.isBlank()) {
            throw new IllegalArgumentException("Tipe tas tidak boleh kosong.");
        }
        this.tipeTas = tipeTas.trim();
    }

    public String getTipeTas() { return tipeTas; }

    @Override
    public String getDetailAtributKhusus() {
        return "[Bag] Tipe: " + tipeTas;
    }

    @Override
    public boolean cocokDipadukanDengan(FashionItem itemLain) {
        return itemLain != null;
    }
}
