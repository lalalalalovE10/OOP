
package com.mycompany.closetta;

import java.io.Serializable;

public class closettamember implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String id;
    private final String nama;

    public closettamember(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void tampilkanInfo() {
        System.out.println(
            "ID Anggota: " + id + " | Nama: " + nama
        );
    }
}