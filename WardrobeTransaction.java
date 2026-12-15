package com.mycompany.closetta.model;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class WardrobeTransaction {
    public static final String DEFAULT_FILE_LOG = "closetta_log.txt";

    public static String catatTransaksi(
        ClosettaMember member,
        FashionItem item,
        LocalDate tanggal,
        String pathLog
    ) throws IOException {
        String catatan = (item instanceof DapatDirawat)
            ? ((DapatDirawat) item).instruksiPerawatan()
            : "Simpan di tempat kering.";

        String barisLog = String.format("[%s] Member: %s (%s) | Item: %s | Catatan: %s%n",
            tanggal, member.getNama(), member.getMemberId(), item.getNama(), catatan);

        try (FileWriter writer = new FileWriter(pathLog, true)) {
            writer.write(barisLog);
        }

        return "Member  : " + member.getNama() + " (" + member.getMemberId() + ")\n"
            + "Item    : " + item.getNama() + "\n"
            + "Tanggal : " + tanggal + "\n"
            + "Status  : Tercatat di log.";
    }
}
