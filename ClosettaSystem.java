package com.mycompany.closetta.model;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Mengelola entitas {@link FashionItem}, keanggotaan {@link ClosettaMember}, aturan bisnis,
 * transaksi lemari, serta persistensi data berbasis File I/O.
 *
 * @author Tim CLOSETTA
 * @version 2.0
 */
public class ClosettaSystem {
    public static final String DEFAULT_FILE_DB = "data_closetta.dat";
    public static final String DEFAULT_FILE_LOG = WardrobeTransaction.DEFAULT_FILE_LOG;
    private static final int MIN_NAMA_SISTEM = 3;

    private String namaSistem;
    private final String fileDatabase;
    private final String fileLog;
    private final WardrobeSpace lemariUtama;
    private ArrayList<FashionItem> daftarItem;
    private HashMap<String, ClosettaMember> dataMember;

    public ClosettaSystem(String namaSistem) {
        this(namaSistem, DEFAULT_FILE_DB, DEFAULT_FILE_LOG);
    }

    public ClosettaSystem(String namaSistem, String fileDatabase, String fileLog) {
        setNamaSistem(namaSistem);
        this.fileDatabase = fileDatabase;
        this.fileLog = fileLog;
        this.lemariUtama = new WardrobeSpace("Lemari Utama", 100);
        this.daftarItem = new ArrayList<>();
        this.dataMember = new HashMap<>();
    }

    public String getNamaSistem() { return namaSistem; }

    public void setNamaSistem(String namaSistem) {
        if (namaSistem == null || namaSistem.trim().length() < MIN_NAMA_SISTEM) {
            throw new IllegalArgumentException("Nama sistem minimal " + MIN_NAMA_SISTEM + " karakter.");
        }
        this.namaSistem = namaSistem.trim();
    }

    public int getJumlahItem() { return this.daftarItem.size(); }

    public int getJumlahMember() { return this.dataMember.size(); }

    public FashionItem getItem(int index) {
        if (index < 0 || index >= daftarItem.size()) {
            throw new IndexOutOfBoundsException("Indeks item tidak valid.");
        }
        return daftarItem.get(index);
    }

    public List<FashionItem> getDaftarItem() {
        return Collections.unmodifiableList(this.daftarItem);
    }

    public List<ClosettaMember> getDaftarMember() {
        return Collections.unmodifiableList(new ArrayList<>(this.dataMember.values()));
    }

    /**
     * Menambahkan objek {@link FashionItem} baru ke dalam koleksi lemari.
     *
     * @param itemBaru objek item fashion yang akan ditambahkan
     * @throws IllegalArgumentException jika item bernilai null
     */
    public void tambahItem(FashionItem itemBaru) {
        if (itemBaru == null) {
            throw new IllegalArgumentException("Objek item tidak boleh null.");
        }
        daftarItem.add(itemBaru);
    }

    public void hapusItem(int index) {
        if (index < 0 || index >= daftarItem.size()) {
            throw new IndexOutOfBoundsException("Indeks item tidak valid.");
        }
        daftarItem.remove(index);
    }

    public FashionItem cariItemByNama(String nama) throws ClosettaException {
        if (nama == null || nama.isBlank()) {
            throw new ClosettaException("Nama pencarian tidak boleh kosong.");
        }
        for (FashionItem item : daftarItem) {
            if (item.getNama().equalsIgnoreCase(nama.trim())) {
                return item;
            }
        }
        throw new ClosettaException("Item \"" + nama + "\" tidak ditemukan.");
    }

    public void tambahMember(ClosettaMember memberBaru) {
        if (memberBaru == null) {
            throw new IllegalArgumentException("Objek member tidak boleh null.");
        }
        if (dataMember.containsKey(memberBaru.getMemberId())) {
            throw new IllegalArgumentException("ID Member " + memberBaru.getMemberId() + " sudah terdaftar.");
        }
        dataMember.put(memberBaru.getMemberId(), memberBaru);
    }

    /**
     * Memvalidasi aturan transaksi pemakaian/peminjaman item dan mencatat log ke berkas teks.
     *
     * @param memberId ID member terdaftar
     * @param indexItem indeks item pada daftar
     * @param tanggal tanggal transaksi
     * @return ringkasan struk transaksi
     * @throws IOException jika gagal menulis ke berkas log
     */
    public String prosesTransaksi(String memberId, int indexItem, LocalDate tanggal) throws IOException {
        if (memberId == null || memberId.isBlank() || tanggal == null) {
            throw new IllegalArgumentException("ID Member dan tanggal wajib diisi.");
        }
        ClosettaMember member = dataMember.get(memberId.trim());
        if (member == null) {
            throw new IllegalArgumentException("Member dengan ID \"" + memberId + "\" belum terdaftar.");
        }
        FashionItem item = getItem(indexItem);
        if (!item.isTersedia()) {
            throw new IllegalStateException("Item \"" + item.getNama() + "\" sedang tidak tersedia.");
        }
        return WardrobeTransaction.catatTransaksi(member, item, tanggal, fileLog);
    }

    public void simpanDataKeFile() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileDatabase))) {
            oos.writeObject(this.daftarItem);
            oos.writeObject(this.dataMember);
        }
    }

    @SuppressWarnings("unchecked")
    public void muatDataDariFile() throws IOException, ClassNotFoundException {
        File file = new File(fileDatabase);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            this.daftarItem = (ArrayList<FashionItem>) ois.readObject();
            this.dataMember = (HashMap<String, ClosettaMember>) ois.readObject();
        }
    }

    public String bacaLogTransaksiTeks() {
        File logFile = new File(fileLog);
        if (!logFile.exists()) {
            return "Belum ada log transaksi pada " + fileLog + ".";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner scanner = new Scanner(logFile)) {
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca log: " + e.getMessage();
        }
        return sb.toString();
    }
}
