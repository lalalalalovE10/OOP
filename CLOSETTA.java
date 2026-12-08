package com.mycompany.closetta;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CLOSETTA extends Application {

    private closettasystem sistemClosetta;
    private WardrobeTransaction transaksiClosetta;

    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    private Label lblPetugasAktif;
    private Label lblStatistik;
    private Label lblStatusBar;
    private TextArea taDaftarItem;
    private TextField tfCari;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.sistemClosetta = new closettasystem();
        this.transaksiClosetta = new WardrobeTransaction();

        if (!sistemClosetta.muatDataDariFile()) {
            isiDataAwal();
            sistemClosetta.simpanDataKeFile();
        }

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        primaryStage.setTitle("CLOSETTA - Login Petugas");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(430);
        primaryStage.setMinHeight(330);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            sistemClosetta.simpanDataKeFile();
            sistemClosetta.catatLogAktivitas("Aplikasi JavaFX ditutup & data disimpan.");
        });

        primaryStage.show();
    }

    private void isiDataAwal() {
        sistemClosetta.tambahItem(new Clothing("C001", "Kemeja Putih", "Uniqlo", "Putih", "Kemeja", "M"));
        sistemClosetta.tambahItem(new Clothing("C002", "Cardigan", "H&M", "Cream", "Outerwear", "L"));
        sistemClosetta.tambahItem(new Clothing("C003", "Blouse Linen", "Zara", "Olive", "Atasan", "M"));
        sistemClosetta.tambahItem(new Accessory("A001", "Jam Tangan", "Casio", "Hitam", "Jam", "Stainless Steel"));
        sistemClosetta.tambahItem(new Bag("B001", "Tote Bag", "Studio", "Cream", "Tote Bag", "Kanvas"));

        sistemClosetta.tambahAnggota(new closettamember("AG001", "Davina"));
        sistemClosetta.tambahAnggota(new closettamember("AG002", "Rayana"));
        sistemClosetta.tambahAnggota(new closettamember("AG003", "Naraya"));
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(14);
        rootLogin.setPadding(new Insets(24));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #F3E5AB;");

        Label lblJudul = new Label("CLOSETTA WARDROBE");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #4D0E12;");

        Label lblSubjudul = new Label("Every piece has its place. (Login: admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #4D0E12;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        lblUser.setStyle("-fx-text-fill: #4D0E12; -fx-font-weight: bold;");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);
        tfUsername.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478; -fx-border-radius: 4; -fx-background-radius: 4;");

        Label lblPass = new Label("Password:");
        lblPass.setStyle("-fx-text-fill: #4D0E12; -fx-font-weight: bold;");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);
        pfPassword.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478; -fx-border-radius: 4; -fx-background-radius: 4;");

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Tekan Enter untuk masuk, atau ESC untuk reset.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #4D0E12;");

        Button btnLogin = new Button("Masuk");
        btnLogin.setPrefWidth(100);
        btnLogin.setStyle("-fx-background-color: #4D0E12; -fx-text-fill: #F3E5AB; -fx-font-weight: bold;");

        Button btnReset = new Button("Reset");
        btnReset.setPrefWidth(100);
        btnReset.setStyle("-fx-background-color: #FFFDF5; -fx-text-fill: #4D0E12; -fx-border-color: #4D0E12; -fx-border-radius: 4; -fx-background-radius: 4;");

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);

        Scene scene = new Scene(rootLogin, 430, 320);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.equalsIgnoreCase("admin") && "1234".equals(pass)) {
                lblPetugasAktif.setText("Petugas: " + user);
                perbaruiTampilan();
                lblStatusBar.setText("Berhasil login sebagai " + user + ".");
                sistemClosetta.catatLogAktivitas("Login GUI berhasil oleh: " + user);

                primaryStage.setTitle("CLOSETTA - Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(840);
                primaryStage.setMinHeight(560);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPassword.clear();
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan 'admin' dan '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #991B1B;");
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());

        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login direset.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #4D0E12;");
        });

        btnLogin.setOnMouseEntered(event ->
                btnLogin.setStyle("-fx-background-color: #6A151B; -fx-text-fill: #FFFDF5; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(event ->
                btnLogin.setStyle("-fx-background-color: #4D0E12; -fx-text-fill: #F3E5AB; -fx-font-weight: bold;"));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut [ESC] ditekan: Form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #4D0E12;");
            }
        });

        return scene;
    }

    private Scene buatSceneDashboard() {
        BorderPane rootDashboard = new BorderPane();
        rootDashboard.setStyle("-fx-background-color: #F3E5AB;");

        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(12, 20, 12, 20));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #4D0E12;");

        Label lblAppTitle = new Label("CLOSETTA WARDROBE DASHBOARD");
        lblAppTitle.setStyle("-fx-text-fill: #F3E5AB; -fx-font-size: 16px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblPetugasAktif = new Label("Petugas: -");
        lblPetugasAktif.setStyle("-fx-text-fill: #F3E5AB; -fx-font-size: 13px;");

        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #F3E5AB; -fx-text-fill: #4D0E12; -fx-font-weight: bold;");

        navbar.getChildren().addAll(lblAppTitle, spacer, lblPetugasAktif, btnLogout);
        rootDashboard.setTop(navbar);

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #E8D793; -fx-border-color: #4D0E12; -fx-border-width: 0 1 0 0;");

        Label lblMenu = new Label("PANEL KONTROL");
        lblMenu.setStyle("-fx-font-weight: bold; -fx-text-fill: #4D0E12;");

        lblStatistik = new Label();
        lblStatistik.setStyle("-fx-font-size: 12px; -fx-text-fill: #4D0E12;");

        Button btnSimpanFile = new Button("Simpan Data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);
        btnSimpanFile.setStyle("-fx-background-color: #4D0E12; -fx-text-fill: #F3E5AB; -fx-font-weight: bold;");

        Button btnRefresh = new Button("Muat Ulang Daftar");
        btnRefresh.setMaxWidth(Double.MAX_VALUE);
        btnRefresh.setStyle("-fx-background-color: #FFFDF5; -fx-text-fill: #4D0E12; -fx-border-color: #4D0E12; -fx-border-radius: 4; -fx-background-radius: 4;");

        Label lblHint = new Label("Tip: Klik ganda area daftar untuk refresh cepat.");
        lblHint.setWrapText(true);
        lblHint.setStyle("-fx-font-size: 11px; -fx-text-fill: #4D0E12;");

        sidebar.getChildren().addAll(lblMenu, lblStatistik, btnSimpanFile, btnRefresh, lblHint);
        rootDashboard.setLeft(sidebar);

        VBox kontenUtama = new VBox(12);
        kontenUtama.setPadding(new Insets(15));
        kontenUtama.setStyle("-fx-background-color: #F3E5AB;");

        Label lblFormHeader = new Label("Tambah Item Wardrobe Baru");
        lblFormHeader.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #4D0E12;");

        GridPane gridItem = new GridPane();
        gridItem.setHgap(10);
        gridItem.setVgap(8);

        ComboBox<String> cbJenis = new ComboBox<>();
        cbJenis.getItems().addAll("Clothing", "Accessory", "Bag");
        cbJenis.setValue("Clothing");
        cbJenis.setPrefWidth(220);
        cbJenis.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        TextField tfId = new TextField();
        tfId.setPromptText("Contoh: C004 / A002 / B002");
        tfId.setPrefWidth(220);
        tfId.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        TextField tfNama = new TextField();
        tfNama.setPromptText("Nama item...");
        tfNama.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        TextField tfBrand = new TextField();
        tfBrand.setPromptText("Brand item...");
        tfBrand.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        TextField tfWarna = new TextField();
        tfWarna.setPromptText("Warna item...");
        tfWarna.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        Label lblAtribut1 = new Label("Jenis Pakaian:");
        lblAtribut1.setStyle("-fx-text-fill: #4D0E12;");
        TextField tfAtribut1 = new TextField();
        tfAtribut1.setPromptText("Contoh: Jaket / Kemeja");
        tfAtribut1.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        Label lblAtribut2 = new Label("Ukuran:");
        lblAtribut2.setStyle("-fx-text-fill: #4D0E12;");
        TextField tfAtribut2 = new TextField();
        tfAtribut2.setPromptText("Contoh: M / L / XL");
        tfAtribut2.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        Button btnTambah = new Button("Tambah Item");
        btnTambah.setStyle("-fx-background-color: #4D0E12; -fx-text-fill: #F3E5AB; -fx-font-weight: bold;");

        Label lblJenis = new Label("Jenis Item:");
        lblJenis.setStyle("-fx-text-fill: #4D0E12;");
        Label lblId = new Label("ID Item:");
        lblId.setStyle("-fx-text-fill: #4D0E12;");
        Label lblNama = new Label("Nama:");
        lblNama.setStyle("-fx-text-fill: #4D0E12;");
        Label lblBrand = new Label("Brand:");
        lblBrand.setStyle("-fx-text-fill: #4D0E12;");
        Label lblWarna = new Label("Warna:");
        lblWarna.setStyle("-fx-text-fill: #4D0E12;");

        gridItem.add(lblJenis, 0, 0);
        gridItem.add(cbJenis, 1, 0);
        gridItem.add(lblId, 0, 1);
        gridItem.add(tfId, 1, 1);
        gridItem.add(lblNama, 0, 2);
        gridItem.add(tfNama, 1, 2);
        gridItem.add(lblBrand, 0, 3);
        gridItem.add(tfBrand, 1, 3);
        gridItem.add(lblWarna, 0, 4);
        gridItem.add(tfWarna, 1, 4);
        gridItem.add(lblAtribut1, 0, 5);
        gridItem.add(tfAtribut1, 1, 5);
        gridItem.add(lblAtribut2, 0, 6);
        gridItem.add(tfAtribut2, 1, 6);
        gridItem.add(btnTambah, 1, 7);

        HBox barCari = new HBox(10);
        barCari.setAlignment(Pos.CENTER_LEFT);
        Label lblCari = new Label("Cari Item:");
        lblCari.setStyle("-fx-text-fill: #4D0E12; -fx-font-weight: bold;");
        tfCari = new TextField();
        tfCari.setPromptText("Ketik ID, nama, atau brand untuk Live Search...");
        tfCari.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");
        HBox.setHgrow(tfCari, Priority.ALWAYS);
        barCari.getChildren().addAll(lblCari, tfCari);

        taDaftarItem = new TextArea();
        taDaftarItem.setEditable(false);
        taDaftarItem.setPrefRowCount(8);
        taDaftarItem.setStyle("-fx-control-inner-background: #FFFDF5; -fx-text-fill: #4D0E12; -fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(taDaftarItem, Priority.ALWAYS);

        kontenUtama.getChildren().addAll(lblFormHeader, gridItem, barCari, taDaftarItem);
        rootDashboard.setCenter(kontenUtama);

        // BOTTOM: Status Bar
        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 15, 8, 15));
        statusBar.setStyle("-fx-background-color: #E8D793; -fx-border-color: #4D0E12; -fx-border-width: 1 0 0 0;");

        lblStatusBar = new Label("Siap digunakan.");
        lblStatusBar.setStyle("-fx-font-size: 12px; -fx-text-fill: #4D0E12;");
        statusBar.getChildren().add(lblStatusBar);
        rootDashboard.setBottom(statusBar);

        // EVENTS
        cbJenis.setOnAction(event -> {
            String jenis = cbJenis.getValue();
            if ("Clothing".equals(jenis)) {
                lblAtribut1.setText("Jenis Pakaian:");
                tfAtribut1.setPromptText("Contoh: Jaket / Kemeja");
                lblAtribut2.setText("Ukuran:");
                tfAtribut2.setPromptText("Contoh: M / L / XL");
            } else {
                lblAtribut1.setText("Accessory".equals(jenis) ? "Jenis Aksesori:" : "Jenis Tas:");
                tfAtribut1.setPromptText("Contoh: Jam / Tote Bag");
                lblAtribut2.setText("Material:");
                tfAtribut2.setPromptText("Contoh: Kulit / Kanvas / Stainless");
            }
        });

        btnTambah.setOnAction(event -> {
            String jenis = cbJenis.getValue();
            String id = tfId.getText().trim();
            String nama = tfNama.getText().trim();
            String brand = tfBrand.getText().trim();
            String warna = tfWarna.getText().trim();
            String attr1 = tfAtribut1.getText().trim();
            String attr2 = tfAtribut2.getText().trim();

            if (id.isEmpty() || nama.isEmpty() || brand.isEmpty()
                    || warna.isEmpty() || attr1.isEmpty() || attr2.isEmpty()) {
                lblStatusBar.setText("Gagal: Semua kolom wajib diisi!");
                return;
            }

            if (sistemClosetta.cariItemById(id) != null) {
                lblStatusBar.setText("Gagal: ID \"" + id + "\" sudah digunakan.");
                return;
            }

            if (sistemClosetta.getJumlahItem() >= sistemClosetta.getKapasitasRuang()) {
                lblStatusBar.setText("Gagal: Kapasitas ruang (" + sistemClosetta.getKapasitasRuang() + ") penuh.");
                return;
            }

            FashionItem itemBaru;
            if ("Clothing".equals(jenis)) {
                itemBaru = new Clothing(id, nama, brand, warna, attr1, attr2);
            } else if ("Accessory".equals(jenis)) {
                itemBaru = new Accessory(id, nama, brand, warna, attr1, attr2);
            } else {
                itemBaru = new Bag(id, nama, brand, warna, attr1, attr2);
            }

            sistemClosetta.tambahItem(itemBaru);
            closettamember anggotaDefault = sistemClosetta.cariAnggota("AG001");
            if (anggotaDefault != null) {
                transaksiClosetta.prosesInteraksi(anggotaDefault, itemBaru);
            }

            tfId.clear();
            tfNama.clear();
            tfBrand.clear();
            tfWarna.clear();
            tfAtribut1.clear();
            tfAtribut2.clear();

            perbaruiTampilan();
            lblStatusBar.setText("Sukses: Item \"" + nama + "\" ditambahkan.");
        });

        btnSimpanFile.setOnAction(event -> {
            sistemClosetta.simpanDataKeFile();
            lblStatusBar.setText("Data berhasil disimpan ke closetta_data.dat.");
        });

        btnRefresh.setOnAction(event -> {
            tfCari.clear();
            perbaruiTampilan();
            lblStatusBar.setText("Daftar item berhasil dimuat ulang.");
        });

        btnLogout.setOnAction(event -> {
            sistemClosetta.simpanDataKeFile();
            primaryStage.setTitle("CLOSETTA - Login Petugas");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(430);
            primaryStage.setMinHeight(330);
            primaryStage.centerOnScreen();
        });

        tfCari.setOnKeyReleased(event -> {
            String kunci = tfCari.getText();
            taDaftarItem.setText(sistemClosetta.cariItemLiveTeks(kunci));
            lblStatusBar.setText("Live Search: \"" + kunci + "\"");
        });

        btnTambah.setOnMouseEntered(event -> {
            btnTambah.setStyle("-fx-background-color: #6A151B; -fx-text-fill: #FFFDF5; -fx-font-weight: bold;");
            lblStatusBar.setText("Klik untuk menambahkan item baru ke CLOSETTA.");
        });

        btnTambah.setOnMouseExited(event ->
                btnTambah.setStyle("-fx-background-color: #4D0E12; -fx-text-fill: #F3E5AB; -fx-font-weight: bold;"));

        taDaftarItem.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tfCari.clear();
                perbaruiTampilan();
                lblStatusBar.setText("Double-click terdeteksi: Daftar item disegarkan.");
            }
        });

        return new Scene(rootDashboard, 880, 580);
    }

    private void perbaruiTampilan() {
        taDaftarItem.setText(sistemClosetta.getSemuaItemTeks());
        lblStatistik.setText(
            "Ruang    : " + sistemClosetta.getNamaRuang() + "\n"
            + "Kapasitas: " + sistemClosetta.getJumlahItem() + "/" + sistemClosetta.getKapasitasRuang() + "\n"
            + "Anggota  : " + sistemClosetta.getJumlahAnggota()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}