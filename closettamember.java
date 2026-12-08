package com.mycompany.closetta;

import java.io.Serializable;

public class closettamember implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String id;
    private final String nama;
    private final String email;

    public closettamember(String id, String nama) {
        this(id, nama, "-");
    }

    public closettamember(String id, String nama, String email) {
        this.id = id;
        this.nama = nama;
        this.email = (email == null || email.trim().isEmpty()) ? "-" : email.trim();
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }

    public void tampilkanInfo() {
        System.out.println(
            "ID Anggota: " + id + " | Nama: " + nama + " | Email: " + email
        );
    }
}