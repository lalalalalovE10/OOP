package com.mycompany.closetta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class DashboardController {

    private closettasystem sistemClosetta;
    private WardrobeTransaction transaksiClosetta;
    private Runnable onLogoutCallback;
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblJudulRuang;
    @FXML private Label lblPetugasAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    @FXML private ToggleGroup tgJenisItem;
    @FXML private RadioButton rbClothing;
    @FXML private RadioButton rbAccessory;
    @FXML private RadioButton rbBag;

    @FXML private TextField tfIdItem;
    @FXML private Label lblErrorId;
    @FXML private TextField tfNamaItem;
    @FXML private Label lblErrorNama;
    @FXML private TextField tfBrand;
    @FXML private Label lblErrorBrand;
    @FXML private TextField tfWarna;
    @FXML private Label lblErrorWarna;
    @FXML private ComboBox<String> cbKategori;
    @FXML private Label lblErrorKategori;
    @FXML private TextField tfTahun;
    @FXML private Label lblErrorTahun;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblErrorTanggal;
    @FXML private Label lblAttr1;
    @FXML private TextField tfAttr1;
    @FXML private Label lblErrorAttr1;
    @FXML private Label lblAttr2;
    @FXML private TextField tfAttr2;
    @FXML private Label lblErrorAttr2;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkTersedia;

    @FXML private TextField tfCariItem;
    @FXML private ListView<String> lvItem;

    @FXML private TextField tfIdAnggota;
    @FXML private Label lblErrorIdAnggota;
    @FXML private TextField tfNamaAnggota;
    @FXML private Label lblErrorNamaAnggota;
    @FXML private TextField tfEmailAnggota;
    @FXML private Label lblErrorEmailAnggota;
    @FXML private CheckBox chkSetujuAnggota;
    @FXML private Label lblErrorSetujuAnggota;
    @FXML private ListView<String> lvAnggota;

    @FXML private TextField tfIdTransaksi;
    @FXML private ComboBox<String> cbPilihItem;
    @FXML private DatePicker dpTanggalTransaksi;
    @FXML private TextArea taLogAktivitas;

    @FXML
    public void initialize() {
        cbKategori.getItems().addAll("Casual", "Formal", "Outerwear", "Sport", "Daily");
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalTransaksi.setValue(LocalDate.now());
    }

    public void initData(closettasystem sistem, WardrobeTransaction transaksi, String namaPetugas, Runnable onLogout) {
        this.sistemClosetta = sistem;
        this.transaksiClosetta = transaksi;
        this.onLogoutCallback = onLogout;
        lblJudulRuang.setText(sistemClosetta.getNamaRuang().toUpperCase());
        lblPetugasAktif.setText("Petugas: " + namaPetugas);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbClothing.isSelected()) {
            lblAttr1.setText("Jenis Pakaian:");
            tfAttr1.setPromptText("Contoh: Kemeja / Jaket");
            lblAttr2.setText("Ukuran:");
            tfAttr2.setPromptText("Contoh: M / L / All Size");
        } else {
            lblAttr1.setText(rbAccessory.isSelected() ? "Jenis Aksesori:" : "Jenis Tas:");
            tfAttr1.setPromptText(rbAccessory.isSelected() ? "Contoh: Jam / Kalung" : "Contoh: Tote Bag / Sling");
            lblAttr2.setText("Material:");
            tfAttr2.setPromptText("Contoh: Stainless / Kanvas / Kulit");
        }
        tfAttr1.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");
        lblErrorAttr1.setText("");
        tfAttr2.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");
        lblErrorAttr2.setText("");
    }

    @FXML
    private void handleAksiItem(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahItem".equals(sumber.getId())) {
            prosesTambahItem();
        } else if ("btnResetItem".equals(sumber.getId())) {
            resetFormItem();
            lblStatusBar.setText("Form item dibersihkan.");
        }
    }

    @FXML
    private void handleKeyFormItem(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahItem();
        }
    }

    private void prosesTambahItem() {
        bersihkanErrorItem();
        boolean isValid = true;

        String id = tfIdItem.getText().trim();
        String nama = tfNamaItem.getText().trim();
        String brand = tfBrand.getText().trim();
        String warna = tfWarna.getText().trim();
        String kategori = cbKategori.getValue();
        String teksTahun = tfTahun.getText().trim();
        LocalDate tglMasuk = dpTanggalMasuk.getValue();
        String attr1 = tfAttr1.getText().trim();
        String attr2 = tfAttr2.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdItem, lblErrorId, "ID item wajib diisi.");
            isValid = false;
        } else if (!id.matches("[A-Za-z0-9]{2,8}")) {
            setErrorField(tfIdItem, lblErrorId, "ID harus 2-8 karakter alfanumerik (cth: C004).");
            isValid = false;
        } else if (sistemClosetta.cariItemById(id) != null) {
            setErrorField(tfIdItem, lblErrorId, "ID \"" + id + "\" sudah digunakan.");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaItem, lblErrorNama, "Nama item wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaItem, lblErrorNama, "Nama item minimal 3 karakter.");
            isValid = false;
        }

        if (brand.isEmpty()) {
            setErrorField(tfBrand, lblErrorBrand, "Brand wajib diisi.");
            isValid = false;
        }

        if (warna.isEmpty()) {
            setErrorField(tfWarna, lblErrorWarna, "Warna wajib diisi.");
            isValid = false;
        }

        if (kategori == null) {
            cbKategori.setStyle("-fx-border-color: #991B1B;");
            lblErrorKategori.setText("Pilih salah satu kategori.");
            isValid = false;
        }

        if (teksTahun.isEmpty()) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun wajib diisi.");
            isValid = false;
        }

        if (tglMasuk == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #991B1B;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tglMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle("-fx-border-color: #991B1B;");
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (attr1.isEmpty()) {
            setErrorField(tfAttr1, lblErrorAttr1, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (attr2.isEmpty()) {
            setErrorField(tfAttr2, lblErrorAttr2, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (sistemClosetta.getJumlahItem() >= sistemClosetta.getKapasitasRuang()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Kapasitas Penuh",
                    "Kapasitas ruang (" + sistemClosetta.getKapasitasRuang() + ") sudah penuh.");
            return;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Item Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah.");
            return;
        }

        try {
            int tahun = Integer.parseInt(teksTahun);
            FashionItem itemBaru;

            if (rbClothing.isSelected()) {
                itemBaru = new Clothing(id, nama, brand, warna, attr1, attr2);
            } else if (rbAccessory.isSelected()) {
                itemBaru = new Accessory(id, nama, brand, warna, attr1, attr2);
            } else {
                itemBaru = new Bag(id, nama, brand, warna, attr1, attr2);
            }

            if (itemBaru.getTahunBeli() != tahun && (tahun < 1900 || tahun > 2026)) {
                throw new IllegalArgumentException("Tahun harus di antara 1900 dan 2026.");
            }

            itemBaru.setKategori(kategori);
            itemBaru.setTanggalMasuk(tglMasuk);
            itemBaru.setCatatan(taCatatan.getText().trim());
            itemBaru.setTersedia(chkTersedia.isSelected());

            sistemClosetta.tambahItem(itemBaru);
            resetFormItem();
            refreshSemuaTampilan();
            lblStatusBar.setText("Item \"" + nama + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Item \"" + nama + "\" berhasil ditambahkan ke CLOSETTA.");

        } catch (NumberFormatException e) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun harus berupa angka bulat.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Tahun hanya boleh diisi angka bulat.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfTahun, lblErrorTahun, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Nilai Di Luar Rentang", e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Menambahkan Item", e.getMessage());
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListItem(tfCariItem.getText());
        lblStatusBar.setText("Live Search aktif: \"" + tfCariItem.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarItem(MouseEvent event) {
        int idxList = lvItem.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }

        try {
            FashionItem terpilih = sistemClosetta.getItemAt(indeksTampil.get(idxList));
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Item",
                        terpilih.getNama(), terpilih.getDetailLengkap());
            } else if (event.getButton() == MouseButton.SECONDARY) {
                lblStatusBar.setText(String.format(
                        "Klik kanan pada '%s' di koordinat (%.0f, %.0f).",
                        terpilih.getNama(), event.getX(), event.getY()));
            }
        } catch (IndexOutOfBoundsException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Indeks", e.getMessage());
        }
    }

    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Item", "Pencarian ID atau Nama Tepat",
                "Masukkan ID atau nama item:", "");

        hasil.ifPresent(kunci -> {
            if (kunci.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                        "Kata kunci pencarian tidak boleh kosong.");
                return;
            }
            try {
                FashionItem ditemukan = sistemClosetta.cariItemObjek(kunci.trim());
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Item Ditemukan",
                        ditemukan.getNama(), ditemukan.getDetailLengkap());
            } catch (exception e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }

    @FXML
    private void handleBeriRating(ActionEvent event) {
        int idxList = lvItem.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan",
                    "Pilih terlebih dahulu satu item pada daftar sebelum memberi rating.");
            return;
        }

        try {
            FashionItem terpilih = sistemClosetta.getItemAt(indeksTampil.get(idxList));
            List<Integer> pilihanBintang = List.of(1, 2, 3, 4, 5);
            Optional<Integer> hasilRating = DialogHelper.tampilkanPilihan(
                    "Beri Rating Item", "Penilaian untuk: " + terpilih.getNama(),
                    "Pilih jumlah bintang (1-5):", 5, pilihanBintang);

            hasilRating.ifPresent(bintang -> {
                terpilih.beriRating(bintang);
                refreshSemuaTampilan();
                lblStatusBar.setText("Rating " + bintang + "/5 diberikan untuk \"" + terpilih.getNama() + "\".");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Rating Tersimpan",
                        "Rating " + bintang + "/5 bintang disimpan untuk \"" + terpilih.getNama() + "\".");
            });
        } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memberi Rating", e.getMessage());
        }
    }

    @FXML
    private void handleHapusItem(ActionEvent event) {
        int idxList = lvItem.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih item yang ingin dihapus dari daftar terlebih dahulu.");
            return;
        }

        int idxAsli = indeksTampil.get(idxList);
        FashionItem target = sistemClosetta.getItemAt(idxAsli);

        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Item: " + target.getNama(),
                "Apakah Anda yakin ingin menghapus item ini dari CLOSETTA?");

        if (setuju) {
            try {
                sistemClosetta.hapusItem(idxAsli);
                refreshSemuaTampilan();
                lblStatusBar.setText("Item \"" + target.getNama() + "\" telah dihapus.");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus",
                        "Data item berhasil dihapus.");
            } catch (IndexOutOfBoundsException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menghapus", e.getMessage());
            }
        }
    }

    @FXML
    private void handleAksiAnggota(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetAnggota".equals(sumber.getId())) {
            resetFormAnggota();
            return;
        }

        bersihkanErrorAnggota();
        boolean isValid = true;

        String id = tfIdAnggota.getText().trim();
        String nama = tfNamaAnggota.getText().trim();
        String email = tfEmailAnggota.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdAnggota, lblErrorIdAnggota, "ID anggota wajib diisi.");
            isValid = false;
        } else if (!id.matches("AG\\d{3,}")) {
            setErrorField(tfIdAnggota, lblErrorIdAnggota, "ID anggota harus format AG + minimal 3 digit (cth: AG004).");
            isValid = false;
        } else if (sistemClosetta.isIdAnggotaTerdaftar(id)) {
            setErrorField(tfIdAnggota, lblErrorIdAnggota, "ID anggota \"" + id + "\" sudah terdaftar.");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaAnggota, lblErrorNamaAnggota, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaAnggota, lblErrorNamaAnggota, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setErrorField(tfEmailAnggota, lblErrorEmailAnggota, "Format email tidak valid (cth: nama@email.com).");
            isValid = false;
        }

        if (!chkSetujuAnggota.isSelected()) {
            lblErrorSetujuAnggota.setText("Wajib menyetujui aturan penggunaan wardrobe.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Anggota Gagal",
                    "Periksa kembali isian ID, Nama, Email, dan persetujuan aturan.");
            return;
        }

        sistemClosetta.tambahAnggota(new closettamember(id, nama, email));
        resetFormAnggota();
        refreshSemuaTampilan();
        lblStatusBar.setText("Anggota baru terdaftar: " + nama + " (" + id + ").");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Berhasil",
                "Anggota " + nama + " berhasil ditambahkan.");
    }

    @FXML
    private void handleProsesTransaksi(ActionEvent event) {
        String idAnggota = tfIdTransaksi.getText().trim();
        int idxItem = cbPilihItem.getSelectionModel().getSelectedIndex();
        LocalDate tgl = dpTanggalTransaksi.getValue();

        if (idAnggota.isEmpty() || idxItem < 0 || tgl == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi ID anggota, pilihan item, dan tanggal interaksi.");
            return;
        }

        closettamember anggota = sistemClosetta.cariAnggota(idAnggota);
        if (anggota == null) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Anggota Tidak Ditemukan",
                    "Anggota dengan ID \"" + idAnggota + "\" belum terdaftar.");
            return;
        }

        FashionItem item = sistemClosetta.getItemAt(idxItem);
        if (!item.isTersedia()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Item Tidak Tersedia",
                    "Item \"" + item.getNama() + "\" sedang tidak tersedia.");
            return;
        }

        String struk = transaksiClosetta.prosesInteraksiGUI(anggota, item, tgl);
        taLogAktivitas.setText(sistemClosetta.bacaLogAktivitasTeks());
        lblStatusBar.setText("Interaksi dicatat untuk " + anggota.getNama() + ".");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Interaksi",
                "Interaksi Berhasil", struk);
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogAktivitas.setText(sistemClosetta.bacaLogAktivitasTeks());
        lblStatusBar.setText("File log_aktivitas.txt berhasil dimuat ulang.");
    }

    @FXML
    private void handleUbahNamaRuang(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Ruang", "Pembaruan Identitas Wardrobe",
                "Masukkan nama ruang baru:", sistemClosetta.getNamaRuang());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama ruang minimal 3 karakter.");
                return;
            }
            sistemClosetta.setNamaRuang(namaBaru.trim());
            lblJudulRuang.setText(sistemClosetta.getNamaRuang().toUpperCase());
            refreshSemuaTampilan();
            lblStatusBar.setText("Nama ruang diubah menjadi: " + namaBaru.trim());
        });
    }

    @FXML
    public void handleSimpanData() {
        sistemClosetta.simpanDataKeFile();
        lblStatusBar.setText("Data berhasil disimpan ke closetta_data.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data item dan anggota telah disimpan ke closetta_data.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");

        if (setuju && onLogoutCallback != null) {
            sistemClosetta.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }

    private void refreshSemuaTampilan() {
        muatListItem(tfCariItem.getText());

        lvAnggota.getItems().clear();
        for (closettamember a : sistemClosetta.getDaftarAnggota()) {
            lvAnggota.getItems().add(a.getId() + " - " + a.getNama() + " (" + a.getEmail() + ")");
        }

        cbPilihItem.getItems().clear();
        for (FashionItem k : sistemClosetta.getDaftarItem()) {
            cbPilihItem.getItems().add(k.getId() + " - " + k.getNama() + " [" + k.getKategori() + "]");
        }

        taLogAktivitas.setText(sistemClosetta.bacaLogAktivitasTeks());
        lblStatistik.setText("Item: " + sistemClosetta.getJumlahItem() + "/" + sistemClosetta.getKapasitasRuang()
                + " | Anggota: " + sistemClosetta.getJumlahAnggota());
    }

    private void muatListItem(String filter) {
        lvItem.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<FashionItem> semua = sistemClosetta.getDaftarItem();

        for (int i = 0; i < semua.size(); i++) {
            FashionItem k = semua.get(i);
            boolean cocok = kunci.isEmpty()
                    || k.getNama().toLowerCase().contains(kunci)
                    || k.getId().toLowerCase().contains(kunci)
                    || k.getBrand().toLowerCase().contains(kunci);

            if (cocok) {
                String ratingInfo = (k.getRating() > 0) ? " [" + k.getRating() + "★]" : "";
                lvItem.getItems().add((indeksTampil.size() + 1) + ". " + k.getInfoTeks()
                        + " (" + k.getKategori() + ")" + ratingInfo);
                indeksTampil.add(i);
            }
        }
    }

    private void resetFormItem() {
        tfIdItem.clear();
        tfNamaItem.clear();
        tfBrand.clear();
        tfWarna.clear();
        cbKategori.getSelectionModel().clearSelection();
        tfTahun.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfAttr1.clear();
        tfAttr2.clear();
        taCatatan.clear();
        chkTersedia.setSelected(true);
        bersihkanErrorItem();
    }

    private void resetFormAnggota() {
        tfIdAnggota.clear();
        tfNamaAnggota.clear();
        tfEmailAnggota.clear();
        chkSetujuAnggota.setSelected(false);
        bersihkanErrorAnggota();
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #991B1B; -fx-background-color: #FFFDF5;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorItem() {
        String normal = "-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;";
        tfIdItem.setStyle(normal); lblErrorId.setText("");
        tfNamaItem.setStyle(normal); lblErrorNama.setText("");
        tfBrand.setStyle(normal); lblErrorBrand.setText("");
        tfWarna.setStyle(normal); lblErrorWarna.setText("");
        cbKategori.setStyle(normal); lblErrorKategori.setText("");
        tfTahun.setStyle(normal); lblErrorTahun.setText("");
        dpTanggalMasuk.setStyle(""); lblErrorTanggal.setText("");
        tfAttr1.setStyle(normal); lblErrorAttr1.setText("");
        tfAttr2.setStyle(normal); lblErrorAttr2.setText("");
    }

    private void bersihkanErrorAnggota() {
        String normal = "-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;";
        tfIdAnggota.setStyle(normal); lblErrorIdAnggota.setText("");
        tfNamaAnggota.setStyle(normal); lblErrorNamaAnggota.setText("");
        tfEmailAnggota.setStyle(normal); lblErrorEmailAnggota.setText("");
        lblErrorSetujuAnggota.setText("");
    }
}