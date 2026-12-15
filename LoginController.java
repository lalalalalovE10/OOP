package com.mycompany.closetta.controller;

import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    private static final String USERNAME_VALID = "admin";
    private static final String PASSWORD_VALID = "1234";
    private static final String STYLE_BTN_NORMAL =
        "-fx-background-color: #7c3aed; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_BTN_HOVER =
        "-fx-background-color: #6d28d9; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_INFO_DEFAULT = "-fx-font-size: 11px; -fx-text-fill: #666666;";
    private static final String STYLE_INFO_ERROR = "-fx-font-size: 11px; -fx-text-fill: #dc2626;";
    private static final String STYLE_INFO_SHORTCUT = "-fx-font-size: 11px; -fx-text-fill: #0284c7;";

    @FXML private TextField tfUsername;
    @FXML private PasswordField pfPassword;
    @FXML private Button btnLogin;
    @FXML private Label lblInfoLogin;

    private Consumer<String> onLoginSuccess;

    @FXML
    public void initialize() {
        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle(STYLE_BTN_HOVER));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle(STYLE_BTN_NORMAL));
    }

    public void setOnLoginSuccess(Consumer<String> onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }

    @FXML
    private void handleLogin() {
        String user = tfUsername.getText().trim();
        String pass = pfPassword.getText();
        if (USERNAME_VALID.equalsIgnoreCase(user) && PASSWORD_VALID.equals(pass)) {
            bersihkanForm("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.", STYLE_INFO_DEFAULT);
            if (onLoginSuccess != null) {
                onLoginSuccess.accept(user);
            }
        } else {
            lblInfoLogin.setText("Login gagal! Gunakan 'admin' dan '1234'.");
            lblInfoLogin.setStyle(STYLE_INFO_ERROR);
        }
    }

    @FXML
    private void handleReset() {
        bersihkanForm("Form login telah dibersihkan.", STYLE_INFO_DEFAULT);
    }

    public void handleShortcutReset() {
        bersihkanForm("Shortcut [ESC] ditekan: Form direset.", STYLE_INFO_SHORTCUT);
    }

    private void bersihkanForm(String pesan, String style) {
        tfUsername.clear();
        pfPassword.clear();
        lblInfoLogin.setText(pesan);
        lblInfoLogin.setStyle(style);
    }
}
