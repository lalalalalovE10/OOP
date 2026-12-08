package com.mycompany.closetta;

import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class CLOSETTA extends Application {

    private closettasystem sistemClosetta;
    private WardrobeTransaction transaksiClosetta;
    private Stage primaryStage;
    private Scene sceneLogin;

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

        primaryStage.setTitle("CLOSETTA - Login Petugas");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(440);
        primaryStage.setMinHeight(340);
        primaryStage.centerOnScreen();

        primaryStage.addEventFilter(WindowEvent.WINDOW_CLOSE_REQUEST, event -> {
            boolean yakinKeluar = DialogHelper.tampilkanKonfirmasi(
                    "Keluar Aplikasi",
                    "Tutup CLOSETTA",
                    "Simpan perubahan data dan tutup aplikasi?");
            if (!yakinKeluar) {
                event.consume();
            } else {
                sistemClosetta.simpanDataKeFile();
                sistemClosetta.catatLogAktivitas("Aplikasi ditutup & data disimpan.");
            }
        });

        primaryStage.show();
    }

    private void isiDataAwal() {
        sistemClosetta.tambahItem(new Clothing("C001", "Kemeja Putih", "Uniqlo", "Putih", "Kemeja", "M"));
        sistemClosetta.tambahItem(new Clothing("C002", "Cardigan", "H&M", "Cream", "Outerwear", "L"));
        sistemClosetta.tambahItem(new Clothing("C003", "Blouse Linen", "Zara", "Olive", "Atasan", "M"));
        sistemClosetta.tambahItem(new Accessory("A001", "Jam Tangan", "Casio", "Hitam", "Jam", "Stainless Steel"));
        sistemClosetta.tambahItem(new Bag("B001", "Tote Bag", "Studio", "Cream", "Tote Bag", "Kanvas"));

        sistemClosetta.tambahAnggota(new closettamember("AG001", "Davina", "davina@example.com"));
        sistemClosetta.tambahAnggota(new closettamember("AG002", "Rayana", "rayana@example.com"));
        sistemClosetta.tambahAnggota(new closettamember("AG003", "Naraya", "naraya@example.com"));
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
        tfUsername.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

        Label lblPass = new Label("Password:");
        lblPass.setStyle("-fx-text-fill: #4D0E12; -fx-font-weight: bold;");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);
        pfPassword.setStyle("-fx-background-color: #FFFDF5; -fx-border-color: #C8B478;");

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
        btnReset.setStyle("-fx-background-color: #FFFDF5; -fx-text-fill: #4D0E12; -fx-border-color: #4D0E12;");

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 440, 340);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                lblInfoLogin.setText("Username dan password wajib diisi!");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #991B1B;");
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Login",
                        "Username dan password tidak boleh kosong.");
                return;
            }

            if (user.equalsIgnoreCase("admin") && "1234".equals(pass)) {
                bukaDashboard(user);
                tfUsername.clear();
                pfPassword.clear();
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan 'admin' dan '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #991B1B;");
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Login Gagal",
                        "Kredensial tidak cocok. Gunakan username 'admin' dan password '1234'.");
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

    private void bukaDashboard(String namaPetugas) {
        try {
            URL fxmlUrl = getClass().getResource("/com/mycompany/closetta/DashboardView.fxml");
            if (fxmlUrl == null) {
                throw new IOException("File DashboardView.fxml tidak ditemukan di resources.");
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent rootDashboard = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(sistemClosetta, transaksiClosetta, namaPetugas, () -> {
                primaryStage.setTitle("CLOSETTA - Login Petugas");
                primaryStage.setScene(sceneLogin);
                primaryStage.setResizable(false);
                primaryStage.setMinWidth(440);
                primaryStage.setMinHeight(340);
                primaryStage.centerOnScreen();
            });

            Scene sceneDashboard = new Scene(rootDashboard, 980, 660);
            KeyCodeCombination ctrlS = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN);
            sceneDashboard.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
                if (ctrlS.match(event)) {
                    controller.handleSimpanData();
                    event.consume();
                }
            });

            sistemClosetta.catatLogAktivitas("Login FXML berhasil oleh: " + namaPetugas);
            primaryStage.setTitle("CLOSETTA - Dashboard Utama");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(880);
            primaryStage.setMinHeight(580);
            primaryStage.centerOnScreen();

        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat FXML",
                    "IOException / LoadException", e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}