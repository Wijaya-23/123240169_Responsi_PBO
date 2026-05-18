/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import util.UITheme;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 *
 * @author HP
 */
public class RegisterFrame {
    private JTextField     tfNamaLengkap;
    private JTextField     tfUsername;
    private JPasswordField pfPassword;
    private JButton        btnDaftar;
    private JButton        btnGoLogin;
    private JLabel         lblStatus;

    public RegisterFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Sistem Manajemen Perpustakaan — Daftar Akun");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(460, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BACKGROUND);
        setLayout(new BorderLayout());

        add(buildHeader(), BorderLayout.NORTH);
        add(buildForm(),   BorderLayout.CENTER);
    }

    // ── Header ────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.PRIMARY);
        panel.setPreferredSize(new Dimension(460, 110));
        panel.setBorder(new EmptyBorder(20, 32, 20, 32));

        JLabel logo = new JLabel("📚 BiblioDesk");
        logo.setFont(UITheme.FONT_LOGO);
        logo.setForeground(UITheme.ACCENT);

        JLabel tagline = new JLabel("Buat akun baru untuk mengakses sistem");
        tagline.setFont(UITheme.FONT_SMALL);
        tagline.setForeground(new Color(0xAAC4E0));

        JPanel teks = new JPanel(new GridLayout(2, 1, 0, 4));
        teks.setOpaque(false);
        teks.add(logo);
        teks.add(tagline);

        panel.add(teks, BorderLayout.CENTER);
        return panel;
    }

    // ── Form ──────────────────────────────────────────────────
    private JPanel buildForm() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BACKGROUND);
        wrapper.setBorder(new EmptyBorder(0, 40, 20, 40));

        JPanel card = UITheme.createCard();
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(380, 400));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.gridx   = 0;
        gbc.weightx = 1;

        // Judul form
        JLabel lblJudul = new JLabel("Daftar Akun Baru");
        lblJudul.setFont(UITheme.FONT_SUBTITLE);
        lblJudul.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(lblJudul, gbc);

        // Nama Lengkap
        gbc.gridy = 1; gbc.insets = new Insets(12, 0, 4, 0);
        card.add(buatLabel("Nama Lengkap"), gbc);
        tfNamaLengkap = UITheme.createTextField(20);
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 8, 0);
        card.add(tfNamaLengkap, gbc);

        // Username
        gbc.gridy = 3; gbc.insets = new Insets(10, 0, 4, 0);
        card.add(buatLabel("Username"), gbc);
        tfUsername = UITheme.createTextField(20);
        tfUsername.setToolTipText("Username harus unik");
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 8, 0);
        card.add(tfUsername, gbc);

        // Password
        gbc.gridy = 5; gbc.insets = new Insets(10, 0, 4, 0);
        card.add(buatLabel("Password"), gbc);
        pfPassword = UITheme.createPasswordField(20);
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 8, 0);
        card.add(pfPassword, gbc);

        // Label status
        lblStatus = new JLabel(" ");
        lblStatus.setFont(UITheme.FONT_SMALL);
        lblStatus.setForeground(UITheme.DANGER);
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(lblStatus, gbc);

        // Tombol Daftar
        btnDaftar = UITheme.createPrimaryButton("  Daftar  ");
        btnDaftar.setPreferredSize(new Dimension(340, UITheme.BTN_HEIGHT));
        gbc.gridy = 8; gbc.insets = new Insets(4, 0, 8, 0);
        card.add(btnDaftar, gbc);

        // Pemisah
        gbc.gridy = 9; gbc.insets = new Insets(4, 0, 8, 0);
        card.add(new JSeparator(), gbc);

        // Link ke Login
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0));
        loginPanel.setOpaque(false);

        JLabel lblAsk = new JLabel("Sudah punya akun?");
        lblAsk.setFont(UITheme.FONT_SMALL);
        lblAsk.setForeground(UITheme.TEXT_SECONDARY);

        btnGoLogin = new JButton("Masuk di sini");
        btnGoLogin.setFont(UITheme.FONT_SMALL);
        btnGoLogin.setForeground(UITheme.PRIMARY_LIGHT);
        btnGoLogin.setContentAreaFilled(false);
        btnGoLogin.setBorderPainted(false);
        btnGoLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        loginPanel.add(lblAsk);
        loginPanel.add(btnGoLogin);
        gbc.gridy = 10; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(loginPanel, gbc);

        wrapper.add(card);
        return wrapper;
    }

    private JLabel buatLabel(String teks) {
        JLabel lbl = new JLabel(teks);
        lbl.setFont(UITheme.FONT_LABEL);
        lbl.setForeground(UITheme.TEXT_SECONDARY);
        return lbl;
    }

    // ══════════════════════════════════════════════════════════
    //  API untuk Controller
    // ══════════════════════════════════════════════════════════

    public String getNamaLengkap() { return tfNamaLengkap.getText().trim(); }
    public String getUsername()    { return tfUsername.getText().trim(); }
    public String getPassword()    { return new String(pfPassword.getPassword()); }

    public JButton getBtnDaftar()  { return btnDaftar; }
    public JButton getBtnGoLogin() { return btnGoLogin; }

    public void setStatus(String msg, boolean isError) {
        lblStatus.setText(msg);
        lblStatus.setForeground(isError ? UITheme.DANGER : UITheme.SUCCESS);
    }

    public void bersihkan() {
        tfNamaLengkap.setText("");
        tfUsername.setText("");
        pfPassword.setText("");
        lblStatus.setText(" ");
    }
}
