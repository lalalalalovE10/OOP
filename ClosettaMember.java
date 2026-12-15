package com.mycompany.closetta.model;

import java.io.Serializable;

public class ClosettaMember implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String POLA_ID = "\\d{6,12}";
    public static final String POLA_EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    private static final int MIN_NAMA = 3;

    private final String memberId;
    private final String nama;
    private final String email;

    public ClosettaMember(String memberId, String nama, String email) {
        if (memberId == null || !memberId.trim().matches(POLA_ID)) {
            throw new IllegalArgumentException("ID Member harus terdiri dari 6-12 digit angka.");
        }
        if (nama == null || nama.trim().length() < MIN_NAMA) {
            throw new IllegalArgumentException("Nama member minimal " + MIN_NAMA + " karakter.");
        }
        if (email == null || !email.trim().matches(POLA_EMAIL)) {
            throw new IllegalArgumentException("Format email tidak valid.");
        }
        this.memberId = memberId.trim();
        this.nama = nama.trim();
        this.email = email.trim();
    }

    public String getMemberId() { return memberId; }
    public String getNama() { return nama; }
    public String getEmail() { return email; }
}
