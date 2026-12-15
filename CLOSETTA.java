package com.mycompany.closetta;

import com.mycompany.closetta.controller.DashboardController;
import com.mycompany.closetta.controller.LoginController;
import com.mycompany.closetta.model.ClosettaSystem;
import com.mycompany.closetta.view.DialogHelper;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

/**
 * Titik awal aplikasi JavaFX CLOSETTA (Bootstrapper & Dependency Injection MVC).
 *
 * @author Tim CLOSETTA
 * @version 2.0
 */
public class CLOSETTA extends Application {
    private static final String PATH_LOGIN_FXML = "/fxml/LoginView.fxml";
    private static final String PATH_DASHBOARD_FXML = "/fxml/DashboardView.fxml";

    private ClosettaSystem closettaSystem;
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.closettaSystem = new ClosettaSystem("CLOSETTA Wardrobe");

        try {
            closettaSystem.muatDataDariFile();
        } catch (IOException | ClassNotFoundException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Peringatan Muat Data",
                "Gagal memuat data awal: " + e.getMessage());
        }

        primaryStage.setOnCloseRequest(event -> {
            try {
                closettaSystem.simpanDataKeFile();
            } catch (IOException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan", e.getMessage());
            }
        });

        tampilkanLogin();
        primaryStage.show();
    }

    private void tampilkanLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_LOGIN_FXML));
            Parent root = loader.load();
            LoginController controller = loader.getController();
            controller.setOnLoginSuccess(this::tampilkanDashboard);

            Scene scene = new Scene(root, 420, 300);
            scene.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ESCAPE) {
                    controller.handleShortcutReset();
                }
            });

            primaryStage.setTitle("CLOSETTA - Login");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat View", e.getMessage());
        }
    }

    private void tampilkanDashboard(String namaPetugas) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_DASHBOARD_FXML));
            Parent root = loader.load();
            DashboardController controller = loader.getController();
            controller.initData(closettaSystem, namaPetugas, this::tampilkanLogin);

            Scene scene = new Scene(root, 960, 660);
            scene.getAccelerators().put(
                new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN),
                controller::handleSimpanData
            );

            primaryStage.setTitle("CLOSETTA - Dashboard");
            primaryStage.setScene(scene);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(820);
            primaryStage.setMinHeight(540);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat View", e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
