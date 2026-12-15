package com.mycompany.closetta.controller;

import com.mycompany.closetta.model.*;
import com.mycompany.closetta.view.DialogHelper;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

/**
 * Controller utama untuk mengatur interaksi pada halaman DashboardView.fxml.
 *
 * @author Tim CLOSETTA
 * @version 2.0
 */
public class DashboardController {
    private static final String STYLE_ERROR_BORDER = "-fx-border-color: #dc2626;";
    private static final List<String> DAFTAR_KATEGORI =
        List.of("Casual", "Formal", "Sporty", "Streetwear", "Office");

    private ClosettaSystem closettaSystem;
    private Runnable onLogoutCallback;
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblJudulSistem;
    @FXML private Label lblPenggunaAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;
    @FXML private RadioButton rbClothing;
    @FXML private RadioButton rbBag;
    @FXML private TextField tfNamaItem;
    @FXML private Label lblErrorNama;
    @FXML private TextField tfBrand;
    @FXML private Label lblErrorBrand;
    @FXML private TextField tfWarna;
    @FXML private Label lblErrorWarna;
    @FXML private ComboBox<String> cbKategori;
    @FXML private TextField tfTahun;
    @FXML private Label lblErrorTahun;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblKhusus;
    @FXML private TextField tfKhusus;
    @FXML private Label lblErrorKhusus;
    @FXML private CheckBox chkTersedia;
    @FXML private TextField tfCariItem;
    @FXML private ListView<String> lvItem;
    @FXML private TextField tfMemberId;
    @FXML private TextField tfNamaMember;
    @FXML private TextField tfEmailMember;
    @FXML private ListView<String> lvMember;
    @FXML private TextField tfIdPinjam;
    @FXML private ComboBox<String> cbPilihItem;
    @FXML private DatePicker dpTanggalPinjam;
    @FXML private TextArea taLogTransaksi;

    @FXML
    public void initialize() {
        cbKategori.getItems().addAll(DAFTAR_KATEGORI);
        cbKategori.setValue("Casual");
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalPinjam.setValue(LocalDate.now());
    }

    public void initData(ClosettaSystem system, String namaPetugas, Runnable onLogout) {
        this.closettaSystem = system;
        this.onLogoutCallback = onLogout;
        lblJudulSistem.setText(closettaSystem.getNamaSistem().toUpperCase());
        lblPenggunaAktif.setText("Petugas: " + namaPetugas);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        bersihkanErrorItem();
        if (rbClothing.isSelected()) {
            lblKhusus.setText("Ukuran (Size):");
            tfKhusus.setPromptText("Contoh: M / L");
        } else if (rbBag.isSelected()) {
            lblKhusus.setText("Tipe Tas:");
            tfKhusus.setPromptText("Contoh: Tote Bag");
        } else {
            lblKhusus.setText("Material Aksesori:");
            tfKhusus.setPromptText("Contoh: Kulit / Perak");
        }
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
        if (!validasiInputItem()) {
            return;
        }
        try {
            FashionItem itemBaru = buatItemDariForm();
            closettaSystem.tambahItem(itemBaru);
            resetFormItem();
            refreshSemuaTampilan();
            lblStatusBar.setText("Item \"" + itemBaru.getNama() + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                "Item \"" + itemBaru.getNama() + "\" ditambahkan ke lemari.");
        } catch (NumberFormatException e) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun produksi harus berupa angka bulat.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Format Angka",
                "Tahun produksi harus berupa angka bulat.");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Validasi Model Gagal", e.getMessage());
        }
    }

    private boolean validasiInputItem() {
        bersihkanErrorItem();
        boolean valid = true;
        if (tfNamaItem.getText().trim().isEmpty()) {
            setErrorField(tfNamaItem, lblErrorNama, "Nama item wajib diisi.");
            valid = false;
        }
        if (tfBrand.getText().trim().isEmpty()) {
            setErrorField(tfBrand, lblErrorBrand, "Brand wajib diisi.");
            valid = false;
        }
        if (tfWarna.getText().trim().isEmpty()) {
            setErrorField(tfWarna, lblErrorWarna, "Warna wajib diisi.");
            valid = false;
        }
        if (tfTahun.getText().trim().isEmpty()) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun produksi wajib diisi.");
            valid = false;
        }
        if (tfKhusus.getText().trim().isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Atribut khusus wajib diisi.");
            valid = false;
        }
        return valid;
    }

    private FashionItem buatItemDariForm() {
        String nama = tfNamaItem.getText().trim();
        String brand = tfBrand.getText().trim();
        String warna = tfWarna.getText().trim();
        int tahun = Integer.parseInt(tfTahun.getText().trim());
        String khusus = tfKhusus.getText().trim();

        FashionItem item;
        if (rbClothing.isSelected()) {
            item = new Clothing(nama, brand, warna, tahun, khusus);
        } else if (rbBag.isSelected()) {
            item = new Bag(nama, brand, warna, tahun, khusus);
        } else {
            item = new Accessory(nama, brand, warna, tahun, khusus);
        }
        item.setKategori(cbKategori.getValue());
        item.setTanggalMasuk(dpTanggalMasuk.getValue());
        item.setTersedia(chkTersedia.isSelected());
        return item;
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListItem(tfCariItem.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariItem.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarItem(MouseEvent event) {
        int idxList = lvItem.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }
        FashionItem terpilih = closettaSystem.getItem(indeksTampil.get(idxList));
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Item",
                terpilih.getNama(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText("Klik kanan pada '" + terpilih.getNama() + "'.");
        }
    }

    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
            "Cari Item", "Pencarian Nama Tepat", "Masukkan nama item:", "");
        hasil.ifPresent(namaCari -> {
            try {
                FashionItem ditemukan = closettaSystem.cariItemByNama(namaCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Ditemukan",
                    ditemukan.getNama(), ditemukan.getDetailLengkap());
            } catch (ClosettaException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan", e.getMessage());
            }
        });
    }

    @FXML
    private void handleHapusItem(ActionEvent event) {
        int idxList = lvItem.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih", "Pilih item terlebih dahulu.");
            return;
        }
        int idxAsli = indeksTampil.get(idxList);
        FashionItem target = closettaSystem.getItem(idxAsli);
        if (DialogHelper.tampilkanKonfirmasi("Konfirmasi Hapus",
            "Hapus " + target.getNama(), "Yakin ingin menghapus item ini?")) {
            closettaSystem.hapusItem(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Item \"" + target.getNama() + "\" dihapus.");
        }
    }

    @FXML
    private void handleDaftarMember(ActionEvent event) {
        try {
            ClosettaMember baru = new ClosettaMember(
                tfMemberId.getText().trim(),
                tfNamaMember.getText().trim(),
                tfEmailMember.getText().trim()
            );
            closettaSystem.tambahMember(baru);
            tfMemberId.clear();
            tfNamaMember.clear();
            tfEmailMember.clear();
            refreshSemuaTampilan();
            lblStatusBar.setText("Member \"" + baru.getNama() + "\" terdaftar.");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Registrasi Gagal", e.getMessage());
        }
    }

    @FXML
    private void handleProsesTransaksi(ActionEvent event) {
        int idxItem = cbPilihItem.getSelectionModel().getSelectedIndex();
        try {
            String struk = closettaSystem.prosesTransaksi(
                tfIdPinjam.getText().trim(),
                idxItem,
                dpTanggalPinjam.getValue()
            );
            refreshSemuaTampilan();
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Transaksi Berhasil", struk);
        } catch (IllegalArgumentException | IllegalStateException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Transaksi Ditolak", e.getMessage());
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menulis Log", e.getMessage());
        }
    }

    @FXML
    private void handleUbahNamaSistem(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
            "Ubah Nama Sistem", "Identitas CLOSETTA", "Nama baru:", closettaSystem.getNamaSistem());
        hasil.ifPresent(namaBaru -> {
            try {
                closettaSystem.setNamaSistem(namaBaru);
                lblJudulSistem.setText(closettaSystem.getNamaSistem().toUpperCase());
                lblStatusBar.setText("Nama sistem diperbarui menjadi " + closettaSystem.getNamaSistem());
            } catch (IllegalArgumentException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Tidak Valid", e.getMessage());
            }
        });
    }

    @FXML
    public void handleSimpanData() {
        try {
            closettaSystem.simpanDataKeFile();
            lblStatusBar.setText("Data tersimpan ke " + ClosettaSystem.DEFAULT_FILE_DB);
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Tersimpan",
                "Data berhasil disimpan ke berkas.");
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan", e.getMessage());
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        try {
            closettaSystem.simpanDataKeFile();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Peringatan Simpan", e.getMessage());
        }
        if (onLogoutCallback != null) {
            onLogoutCallback.run();
        }
    }

    private void refreshSemuaTampilan() {
        muatListItem(tfCariItem.getText());

        lvMember.getItems().clear();
        for (ClosettaMember m : closettaSystem.getDaftarMember()) {
            lvMember.getItems().add(m.getMemberId() + " - " + m.getNama() + " (" + m.getEmail() + ")");
        }

        cbPilihItem.getItems().clear();
        for (FashionItem item : closettaSystem.getDaftarItem()) {
            cbPilihItem.getItems().add(item.getNama() + " [" + item.getKategori() + "]");
        }

        taLogTransaksi.setText(closettaSystem.bacaLogTransaksiTeks());
        lblStatistik.setText("Item: " + closettaSystem.getJumlahItem()
            + " | Member: " + closettaSystem.getJumlahMember());
    }

    private void muatListItem(String filter) {
        lvItem.getItems().clear();
        indeksTampil.clear();
        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        List<FashionItem> semua = closettaSystem.getDaftarItem();
        for (int i = 0; i < semua.size(); i++) {
            FashionItem item = semua.get(i);
            if (kunci.isEmpty() || item.getNama().toLowerCase().contains(kunci)) {
                lvItem.getItems().add((indeksTampil.size() + 1) + ". " + item.getInfoTeks());
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle(STYLE_ERROR_BORDER);
        labelError.setText(pesan);
    }

    private void bersihkanErrorItem() {
        tfNamaItem.setStyle(""); tfBrand.setStyle(""); tfWarna.setStyle("");
        tfTahun.setStyle(""); tfKhusus.setStyle("");
        lblErrorNama.setText(""); lblErrorBrand.setText(""); lblErrorWarna.setText("");
        lblErrorTahun.setText(""); lblErrorKhusus.setText("");
    }

    private void resetFormItem() {
        bersihkanErrorItem();
        tfNamaItem.clear(); tfBrand.clear(); tfWarna.clear();
        tfTahun.clear(); tfKhusus.clear();
        cbKategori.setValue("Casual");
        dpTanggalMasuk.setValue(LocalDate.now());
        chkTersedia.setSelected(true);
        rbClothing.setSelected(true);
        handlePilihJenis(null);
    }
}
