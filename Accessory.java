
package com.mycompany.closetta;

public class Accessory extends FashionItem implements DapatDipadukan {

    private String jenisAksesori;
    private String material;

    public Accessory(String id, String nama, String brand, String warna,
                     String jenisAksesori, String material) {
        super(id, nama, brand, warna);
        this.setJenisAksesori(jenisAksesori);
        this.setMaterial(material);
    }

    public String getJenisAksesori() {
        return jenisAksesori;
    }

    public void setJenisAksesori(String jenisAksesori) {
        if (jenisAksesori != null && !jenisAksesori.trim().isEmpty()) {
            this.jenisAksesori = jenisAksesori.trim();
        } else {
            System.out.println("Jenis aksesori tidak boleh kosong!");
        }
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material != null && !material.trim().isEmpty()) {
            this.material = material.trim();
        } else {
            System.out.println("Material aksesori tidak boleh kosong!");
        }
    }

    @Override
    public void tampilkanInfo() {
        System.out.printf(
            "[ACCESSORY] ID: %-8s | Nama: %-18s | Brand: %-15s | Warna: %-10s | Jenis: %-12s | Material: %s%n",
            getId(), getNama(), getBrand(), getWarna(),
            jenisAksesori, material
        );
    }
    
    @Override
    public String getInfoTeks() {
        return String.format(
            "[ACCESSORY] %s | ID: %s | Brand: %s | Warna: %s | Jenis: %s | Material: %s",
            getNama(), getId(), getBrand(), getWarna(), jenisAksesori, material
        );
    }
    
    @Override
    public void gunakanItem() {
        System.out.println(
            getNama() + " sedang digunakan sebagai aksesori."
        );
    }

    public void tampilkanTipsStyling() {
        System.out.println(
            "Tips styling: Gunakan " + getNama()
            + " untuk melengkapi pakaian dengan warna yang serasi."
        );
    }

    @Override
    public void padukanOutfit() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
