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
public class LoginFrame extends JFrame{
    private JTextField     tfUsername;
    private JPasswordField pfPassword;
    private JButton        btnLogin;
    private JButton        btnGoRegister;
    private JLabel         lblPesan;

    public LoginFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Sistem Manajemen Perpustakaan — Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(460, 560);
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
        panel.setPreferredSize(new Dimension(460, 130));
        panel.setBorder(new EmptyBorder(24, 32, 24, 32));

        JLabel logo = new JLabel("📚 BiblioDesk");
        logo.setFont(UITheme.FONT_LOGO);
        logo.setForeground(UITheme.ACCENT);

        JLabel tagline = new JLabel("Sistem Manajemen Perpustakaan Digital");
        tagline.setFont(UITheme.FONT_SMALL);
        tagline.setForeground(new Color(0xAAC4E0));

        JPanel teks = new JPanel(new GridLayout(2, 1, 0, 6));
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
        card.setPreferredSize(new Dimension(380, 360));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.gridx   = 0;
        gbc.weightx = 1;
        gbc.insets  = new Insets(6, 0, 6, 0);

        // Judul form
        JLabel lblJudul = new JLabel("Masuk ke Akun Anda");
        lblJudul.setFont(UITheme.FONT_SUBTITLE);
        lblJudul.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridy = 0; card.add(lblJudul, gbc);

        gbc.gridy = 1; card.add(Box.createVerticalStrut(4), gbc);

        // Field Username
        gbc.gridy = 2; gbc.insets = new Insets(10, 0, 4, 0);
        card.add(buatLabel("Username"), gbc);

        tfUsername = UITheme.createTextField(20);
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 8, 0);
        card.add(tfUsername, gbc);

        // Field Password
        gbc.gridy = 4; gbc.insets = new Insets(10, 0, 4, 0);
        card.add(buatLabel("Password"), gbc);

        pfPassword = UITheme.createPasswordField(20);
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 6, 0);
        card.add(pfPassword, gbc);

        // Label pesan (error / sukses)
        lblPesan = new JLabel(" ");
        lblPesan.setFont(UITheme.FONT_SMALL);
        lblPesan.setForeground(UITheme.DANGER);
        gbc.gridy = 6; card.add(lblPesan, gbc);

        // Tombol Login
        btnLogin = UITheme.createPrimaryButton("  Masuk  ");
        btnLogin.setPreferredSize(new Dimension(340, UITheme.BTN_HEIGHT));
        gbc.gridy = 7; gbc.insets = new Insets(6, 0, 8, 0);
        card.add(btnLogin, gbc);

        // Pemisah
        gbc.gridy = 8; gbc.insets = new Insets(4, 0, 8, 0);
        card.add(new JSeparator(), gbc);

        // Link ke Register
        JPanel regPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0));
        regPanel.setOpaque(false);

        JLabel lblAsk = new JLabel("Belum punya akun?");
        lblAsk.setFont(UITheme.FONT_SMALL);
        lblAsk.setForeground(UITheme.TEXT_SECONDARY);

        btnGoRegister = new JButton("Daftar sekarang");
        btnGoRegister.setFont(UITheme.FONT_SMALL);
        btnGoRegister.setForeground(UITheme.PRIMARY_LIGHT);
        btnGoRegister.setContentAreaFilled(false);
        btnGoRegister.setBorderPainted(false);
        btnGoRegister.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        regPanel.add(lblAsk);
        regPanel.add(btnGoRegister);
        gbc.gridy = 9; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(regPanel, gbc);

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

    public String getUsername() { return tfUsername.getText().trim(); }
    public String getPassword() { return new String(pfPassword.getPassword()); }

    public JButton getBtnLogin()      { return btnLogin; }
    public JButton getBtnGoRegister() { return btnGoRegister; }

    /** Menambahkan listener Enter pada field username dan password. */
    public void addEnterListener(Runnable action) {
        java.awt.event.ActionListener al = e -> action.run();
        tfUsername.addActionListener(al);
        pfPassword.addActionListener(al);
    }

    public void setPesan(String msg) {
        lblPesan.setText(msg);
        lblPesan.setForeground(msg.startsWith("✓") ? UITheme.SUCCESS : UITheme.DANGER);
    }

    public void bersihkan() {
        tfUsername.setText("");
        pfPassword.setText("");
        lblPesan.setText(" ");
    }
}
