package com.mycompany.closetta.model;

import java.io.Serializable;

public class WardrobeSpace implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String namaLemari;
    private final int kapasitas;

    public WardrobeSpace(String namaLemari, int kapasitas) {
        this.namaLemari = namaLemari;
        this.kapasitas = kapasitas;
    }

    public String getNamaLemari() { return namaLemari; }
    public int getKapasitas() { return kapasitas; }
}
