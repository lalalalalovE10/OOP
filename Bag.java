package com.mycompany.closetta;

public class Bag extends FashionItem implements DapatDirawat {

    private String jenisTas;
    private String material;

    public Bag(String id, String nama, String brand, String warna,
               String jenisTas, String material) {
        super(id, nama, brand, warna);
        this.setJenisTas(jenisTas);
        this.setMaterial(material);
    }

    public String getJenisTas() {
        return jenisTas;
    }

    public void setJenisTas(String jenisTas) {
        if (jenisTas != null && !jenisTas.trim().isEmpty()) {
            this.jenisTas = jenisTas.trim();
        } else {
            System.out.println("Jenis tas tidak boleh kosong!");
        }
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material != null && !material.trim().isEmpty()) {
            this.material = material.trim();
        } else {
            System.out.println("Material tas tidak boleh kosong!");
        }
    }

    @Override
    public void tampilkanInfo() {
        System.out.printf(
            "[BAG] ID: %-8s | Nama: %-18s | Brand: %-15s | Warna: %-10s | Jenis: %-12s | Material: %s%n",
            getId(), getNama(), getBrand(), getWarna(),
            jenisTas, material
        );
    }
    
    @Override
    public String getInfoTeks() {
        return String.format(
            "[BAG] %s | ID: %s | Brand: %s | Warna: %s | Jenis: %s | Material: %s",
            getNama(), getId(), getBrand(), getWarna(), jenisTas, material
        );
    }

    @Override
    public void gunakanItem() {
        System.out.println(
            getNama() + " sedang digunakan untuk membawa barang."
        );
    }

    @Override
    public void rawatItem() {
        System.out.println(
            "Tips perawatan: Bersihkan " + getNama()
            + " sesuai jenis materialnya dan simpan di tempat kering."
        );
    }
}
