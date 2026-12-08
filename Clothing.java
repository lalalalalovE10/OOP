
package com.mycompany.closetta;

public class Clothing extends FashionItem
        implements DapatDipadukan, DapatDirawat {

    private String jenisPakaian;
    private String ukuran;

    public Clothing(String id, String nama, String brand, String warna,
                    String jenisPakaian, String ukuran) {
        super(id, nama, brand, warna);
        this.setJenisPakaian(jenisPakaian);
        this.setUkuran(ukuran);
    }

    public String getJenisPakaian() {
        return jenisPakaian;
    }

    public void setJenisPakaian(String jenisPakaian) {
        if (jenisPakaian != null && !jenisPakaian.trim().isEmpty()) {
            this.jenisPakaian = jenisPakaian.trim();
        } else {
            System.out.println("Jenis pakaian tidak boleh kosong!");
        }
    }

    public String getUkuran() {
        return ukuran;
    }

    public void setUkuran(String ukuran) {
        if (ukuran != null && !ukuran.trim().isEmpty()) {
            this.ukuran = ukuran.trim();
        } else {
            System.out.println("Ukuran tidak boleh kosong!");
        }
    }

    @Override
    public void tampilkanInfo() {
        System.out.printf(
            "[CLOTHING] ID: %-8s | Nama: %-18s | Brand: %-15s | Warna: %-10s | Jenis: %-12s | Ukuran: %s%n",
            getId(), getNama(), getBrand(), getWarna(),
            jenisPakaian, ukuran
        );
    }
    
    @Override
    public String getInfoTeks() {
        return String.format(
            "[CLOTHING] %s | ID: %s | Brand: %s | Warna: %s | Jenis: %s | Ukuran: %s",
            getNama(), getId(), getBrand(), getWarna(), jenisPakaian, ukuran
        );
    }

    @Override
    public void gunakanItem() {
        System.out.println(getNama() + " sedang dikenakan.");
    }

    public void tampilkanTipsStyling() {
        System.out.println(
            "Tips styling: Padukan " + getNama()
            + " dengan bawahan dan aksesori yang sesuai."
        );
    }

    @Override
    public void rawatItem() {
        System.out.println(
            "Tips perawatan: Cuci " + getNama()
            + " sesuai petunjuk pada label pakaian."
        );
    }

    @Override
    public void padukanOutfit() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
