package com.mycompany.closetta;

import java.io.File;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class closettasystem {

    private final wardrobespace ruangWardrobe;
    private final ArrayList<FashionItem> wardrobe;
    private final HashMap<String, closettamember> dataAnggota;

    public closettasystem() {
        this.ruangWardrobe =
                new wardrobespace("CLOSETTA Personal Wardrobe", 50);

        this.wardrobe = new ArrayList<>();
        this.dataAnggota = new HashMap<>();
    }

    public String getNamaRuang() {
        return ruangWardrobe.getNamaRuang();
    }

    public void setNamaRuang(String namaBaru) {
        if (namaBaru != null && !namaBaru.trim().isEmpty()) {
            ruangWardrobe.setNamaRuang(namaBaru.trim());
        }
    }

    public int getKapasitasRuang() {
        return ruangWardrobe.getKapasitas();
    }

    public int getJumlahAnggota() {
        return dataAnggota.size();
    }

    public ArrayList<FashionItem> getDaftarItem() {
        return this.wardrobe;
    }

    public ArrayList<closettamember> getDaftarAnggota() {
        return new ArrayList<>(this.dataAnggota.values());
    }

    public FashionItem getItemAt(int index) {
        if (index < 0 || index >= wardrobe.size()) {
            throw new IndexOutOfBoundsException("Indeks item tidak valid: " + index);
        }
        return wardrobe.get(index);
    }

    public void hapusItem(int index) {
        if (index < 0 || index >= wardrobe.size()) {
            throw new IndexOutOfBoundsException("Indeks item tidak valid.");
        }
        FashionItem dihapus = wardrobe.remove(index);
        FashionItem.totalItemBerhasilDibuat = wardrobe.size();
        catatLogAktivitas("Item dihapus: " + dihapus.getId() + " - " + dihapus.getNama());
    }

    public void tampilkanInfoRuang() {
        System.out.println("\n--- Komponen Internal (Composition) ---");
        ruangWardrobe.tampilkanInfo();
    }

    public void tambahItem(FashionItem item) {
        if (item == null) {
            System.out.println("Item tidak valid dan tidak dapat ditambahkan.");
            return;
        }

        if (cariItemById(item.getId()) != null) {
            System.out.println("Item gagal ditambahkan: ID sudah digunakan.");
            return;
        }

        wardrobe.add(item);
        System.out.println("Item " + item.getNama() + " berhasil ditambahkan.");
        catatLogAktivitas("Item ditambahkan: " + item.getId() + " - " + item.getNama());
    }

    public void lihatSemuaItem() {
        System.out.println("\n--- Daftar Item Wardrobe (Aggregation) ---");
        if (wardrobe.isEmpty()) {
            System.out.println("Wardrobe masih kosong.");
            return;
        }

        for (int i = 0; i < wardrobe.size(); i++) {
            System.out.print((i + 1) + ". ");
            wardrobe.get(i).tampilkanInfo();
        }
        System.out.println("Total item: " + wardrobe.size());
    }

    public String getSemuaItemTeks() {
        if (wardrobe.isEmpty()) {
            return "Belum ada item yang tersimpan di CLOSETTA.";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < wardrobe.size(); i++) {
            sb.append(i + 1).append(". ")
              .append(wardrobe.get(i).getInfoTeks())
              .append("\n");
        }
        return sb.toString();
    }

    public String cariItemLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaItemTeks();
        }

        String kunci = kataKunci.trim().toLowerCase();
        StringBuilder sb = new StringBuilder();
        int nomor = 1;

        for (FashionItem item : wardrobe) {
            boolean cocokNama = item.getNama() != null && item.getNama().toLowerCase().contains(kunci);
            boolean cocokId = item.getId() != null && item.getId().toLowerCase().contains(kunci);
            boolean cocokBrand = item.getBrand() != null && item.getBrand().toLowerCase().contains(kunci);

            if (cocokNama || cocokId || cocokBrand) {
                sb.append(nomor++).append(". ").append(item.getInfoTeks()).append("\n");
            }
        }

        if (sb.length() == 0) {
            return "Tidak ada item yang cocok dengan kata kunci: \"" + kataKunci + "\"";
        }
        return sb.toString();
    }

    public FashionItem cariItem(String kataKunci) {
        if (kataKunci == null) {
            return null;
        }

        for (FashionItem item : wardrobe) {
            if (item.getId().equalsIgnoreCase(kataKunci)
                    || item.getNama().equalsIgnoreCase(kataKunci)) {
                return item;
            }
        }
        return null;
    }

    public FashionItem cariItemObjek(String kataKunci) throws exception {
        FashionItem hasil = cariItem(kataKunci);
        if (hasil == null) {
            throw new exception("Item \"" + kataKunci + "\" tidak ditemukan di CLOSETTA.");
        }
        return hasil;
    }

    public FashionItem cariItemById(String id) {
        if (id == null) {
            return null;
        }

        for (FashionItem item : wardrobe) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    public boolean isIdAnggotaTerdaftar(String id) {
        return id != null && dataAnggota.containsKey(id.trim());
    }

    public void tambahAnggota(closettamember anggota) {
        if (anggota == null) {
            System.out.println("Data anggota tidak valid.");
            return;
        }

        if (dataAnggota.containsKey(anggota.getId())) {
            System.out.println("Anggota gagal ditambahkan: ID sudah digunakan.");
            return;
        }

        dataAnggota.put(anggota.getId(), anggota);
        System.out.println("Anggota " + anggota.getNama() + " berhasil ditambahkan.");
        catatLogAktivitas("Anggota ditambahkan: " + anggota.getId() + " - " + anggota.getNama());
    }

    public closettamember cariAnggota(String id) {
        if (id == null || !dataAnggota.containsKey(id)) {
            return null;
        }
        return dataAnggota.get(id);
    }

    public void lihatSemuaAnggota() {
        System.out.println("\n--- Daftar Anggota (Aggregation) ---");
        if (dataAnggota.isEmpty()) {
            System.out.println("Belum ada anggota terdaftar.");
            return;
        }

        for (Map.Entry<String, closettamember> entry : dataAnggota.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().getNama());
        }
        System.out.println("Total anggota: " + dataAnggota.size());
    }

    public void simpanDataKeFile() {
        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream("closetta_data.dat"))) {

            output.writeObject(wardrobe);
            output.writeObject(dataAnggota);

            System.out.println("\nData CLOSETTA berhasil disimpan!");
            System.out.println("Jumlah item tersimpan: " + wardrobe.size());
            System.out.println("Jumlah anggota tersimpan: " + dataAnggota.size());
            System.out.println("Lokasi file: closetta_data.dat");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public boolean muatDataDariFile() {
        File file = new File("closetta_data.dat");
        if (!file.exists()) {
            System.out.println("File data belum tersedia. Data awal akan dibuat.");
            return false;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            ArrayList<FashionItem> itemTersimpan = (ArrayList<FashionItem>) input.readObject();
            HashMap<String, closettamember> anggotaTersimpan = (HashMap<String, closettamember>) input.readObject();

            wardrobe.clear();
            wardrobe.addAll(itemTersimpan);

            dataAnggota.clear();
            dataAnggota.putAll(anggotaTersimpan);

            System.out.println("\nData CLOSETTA berhasil dimuat!");
            System.out.println("Jumlah item dimuat: " + wardrobe.size());
            System.out.println("Jumlah anggota dimuat: " + dataAnggota.size());
            return true;

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
            return false;
        }
    }

    public void catatLogAktivitas(String aktivitas) {
        try (FileWriter penulis = new FileWriter("log_aktivitas.txt", true)) {
            penulis.write(aktivitas + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Gagal menulis log: " + e.getMessage());
        }
    }

    public String bacaLogAktivitasTeks() {
        File file = new File("log_aktivitas.txt");
        if (!file.exists()) {
            return "Belum ada catatan pada log_aktivitas.txt.";
        }

        StringBuilder sb = new StringBuilder();
        try (Scanner pembaca = new Scanner(file)) {
            while (pembaca.hasNextLine()) {
                sb.append(pembaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return sb.length() == 0 ? "File log belum memiliki catatan." : sb.toString();
    }

    public void bacaLogAktivitas() {
        System.out.println("\n=== RIWAYAT AKTIVITAS CLOSETTA ===");
        System.out.println(bacaLogAktivitasTeks());
    }

    public int getJumlahItem() {
        return wardrobe.size();
    }
}