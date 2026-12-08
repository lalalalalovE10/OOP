package com.mycompany.closetta;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class WardrobeTransaction {

    public void prosesInteraksi(closettamember anggota, FashionItem item) {
        prosesInteraksiGUI(anggota, item, LocalDate.now());
    }

    public String prosesInteraksiGUI(closettamember anggota, FashionItem item, LocalDate tanggal) {
        if (anggota == null || item == null) {
            System.out.println("Interaksi gagal: data anggota atau item tidak valid.");
            return "Interaksi gagal: data anggota atau item tidak valid.";
        }

        LocalDate tglEfektif = (tanggal != null) ? tanggal : LocalDate.now();
        StringBuilder struk = new StringBuilder();
        struk.append("Anggota : ").append(anggota.getNama()).append(" (").append(anggota.getId()).append(")\n");
        struk.append("Item    : ").append(item.getNama()).append(" [").append(item.getId()).append("]\n");
        struk.append("Tanggal : ").append(tglEfektif).append("\n");
        struk.append("Status  : Interaksi berhasil diproses.\n");

        item.gunakanItem();

        if (item instanceof DapatDipadukan) {
            DapatDipadukan styling = (DapatDipadukan) item;
            styling.tampilkanTipsStyling();
            struk.append("Fitur   : Mendukung padupadan outfit.\n");
        }

        if (item instanceof DapatDirawat) {
            DapatDirawat perawatan = (DapatDirawat) item;
            perawatan.rawatItem();
            struk.append("Perawatan: Memerlukan perawatan khusus.\n");
        }

        String barisLog = "[" + tglEfektif + "] Anggota " + anggota.getId() + " (" + anggota.getNama()
                + ") memilih item " + item.getId() + " (" + item.getNama() + ")";

        try (FileWriter penulis = new FileWriter("log_aktivitas.txt", true)) {
            penulis.write(barisLog + System.lineSeparator());
        } catch (IOException e) {
            struk.append("Catatan log gagal ditulis: ").append(e.getMessage()).append("\n");
        }

        return struk.toString();
    }
}