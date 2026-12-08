package com.mycompany.closetta;

import java.io.Serializable;

public class wardrobespace implements Serializable {

    private static final long serialVersionUID = 1L;

    private String namaRuang;
    private int kapasitas;

    public wardrobespace(String namaRuang, int kapasitas) {
        this.namaRuang = namaRuang;
        this.kapasitas = Math.max(1, kapasitas);
    }

    public String getNamaRuang() {
        return namaRuang;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void tampilkanInfo() {
        System.out.println("Nama komponen : " + namaRuang);
        System.out.println("Kapasitas     : " + kapasitas + " item");
        System.out.println("Status        : Komponen internal closettasystem.");
    }

    void setNamaRuang(String trim) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}