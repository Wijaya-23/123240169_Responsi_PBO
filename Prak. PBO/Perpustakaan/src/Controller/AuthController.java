/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.User;
import Model.UserDAO;
import View.LoginFrame;
import View.RegisterFrame;

import javax.swing.*;

/**
 *
 * @author HP
 */
public class AuthController {
    private final LoginFrame    loginFrame;
    private final UserDAO       userDAO;

    private static final int MAKS_PERCOBAAN = 3;
    private int percobaan = 0;

    // ══════════════════════════════════════════════════════════
    //  Konstruktor
    // ══════════════════════════════════════════════════════════

    public AuthController(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        this.userDAO    = new UserDAO();
        pasangListenerLogin();
    }

    // ══════════════════════════════════════════════════════════
    //  LOGIN
    // ══════════════════════════════════════════════════════════

    private void pasangListenerLogin() {
        loginFrame.getBtnLogin().addActionListener(e -> prosesLogin());
        loginFrame.getBtnGoRegister().addActionListener(e -> bukaRegister());
        loginFrame.addEnterListener(this::prosesLogin);
    }

    /** Memproses percobaan login. */
    private void prosesLogin() {
        String username = loginFrame.getUsername();
        String password = loginFrame.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            loginFrame.setPesan("Username dan password tidak boleh kosong.");
            return;
        }

        User user = userDAO.login(username, password);

        if (user != null) {
            // ── Login berhasil ────────────────────────────
            percobaan = 0;
            loginFrame.setPesan("✓ Login berhasil. Memuat aplikasi...");
            loginFrame.setVisible(false);

            // Buka halaman utama via ItemController
            ItemController itemCtrl = new ItemController(user);
            itemCtrl.getMainFrame().setVisible(true);

            loginFrame.dispose();

        } else {
            // ── Login gagal ───────────────────────────────
            percobaan++;
            int sisa = MAKS_PERCOBAAN - percobaan;

            if (percobaan >= MAKS_PERCOBAAN) {
                JOptionPane.showMessageDialog(loginFrame,
                    "Anda telah gagal login sebanyak " + MAKS_PERCOBAAN + " kali.\n" +
                    "Program akan ditutup secara otomatis.",
                    "Batas Login Terlampaui",
                    JOptionPane.ERROR_MESSAGE);
                System.exit(0);
            } else {
                loginFrame.setPesan("Username atau password salah. Sisa percobaan: " + sisa);
            }
        }
    }

    // ══════════════════════════════════════════════════════════
    //  REGISTER
    // ══════════════════════════════════════════════════════════

    /** Membuka RegisterFrame dan memasang controller-nya. */
    private void bukaRegister() {
        RegisterFrame registerFrame = new RegisterFrame();
        pasangListenerRegister(registerFrame);
        loginFrame.setVisible(false);
        registerFrame.setVisible(true);
    }

    /** Memasang listener untuk semua aksi pada RegisterFrame. */
    private void pasangListenerRegister(RegisterFrame registerFrame) {
        registerFrame.getBtnDaftar().addActionListener(e ->
            prosesRegister(registerFrame));

        registerFrame.getBtnGoLogin().addActionListener(e ->
            kembaliKeLogin(registerFrame));
    }

    /** Memproses pendaftaran akun baru. */
    private void prosesRegister(RegisterFrame registerFrame) {
        String nama     = registerFrame.getNamaLengkap();
        String username = registerFrame.getUsername();
        String password = registerFrame.getPassword();

        // Validasi tidak boleh kosong
        if (nama.isEmpty() || username.isEmpty() || password.isEmpty()) {
            registerFrame.setStatus("Semua field harus diisi.", true);
            return;
        }

        // Validasi panjang minimum
        if (username.length() < 3) {
            registerFrame.setStatus("Username minimal 3 karakter.", true);
            return;
        }
        if (password.length() < 4) {
            registerFrame.setStatus("Password minimal 4 karakter.", true);
            return;
        }

        try {
            User baru = new User(0, nama, username, password);
            boolean berhasil = userDAO.register(baru);

            if (berhasil) {
                JOptionPane.showMessageDialog(registerFrame,
                    "Akun berhasil dibuat!\nSilakan login dengan akun Anda.",
                    "Registrasi Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
                kembaliKeLogin(registerFrame);
            } else {
                registerFrame.setStatus("Registrasi gagal. Coba lagi.", true);
            }

        } catch (RuntimeException ex) {
            // Username duplikat
            registerFrame.setStatus(ex.getMessage(), true);
        }
    }

    /** Menutup RegisterFrame dan membuka kembali LoginFrame. */
    private void kembaliKeLogin(RegisterFrame registerFrame) {
        loginFrame.bersihkan();
        loginFrame.setVisible(true);
        registerFrame.dispose();
    }

    public LoginFrame getLoginFrame() { return loginFrame; }
}
