/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 *
 * @author HP
 */
public class UITheme {
     // ── Palet Warna ───────────────────────────────────────────
    public static final Color PRIMARY        = new Color(0x1E3A5F);
    public static final Color PRIMARY_LIGHT  = new Color(0x2E5E9A);
    public static final Color ACCENT         = new Color(0xE8A838);
    public static final Color ACCENT_DARK    = new Color(0xC68A1A);
    public static final Color BACKGROUND     = new Color(0xF4F6FA);
    public static final Color SURFACE        = Color.WHITE;
    public static final Color SURFACE_ALT    = new Color(0xEEF2F8);
    public static final Color TEXT_PRIMARY   = new Color(0x1A2744);
    public static final Color TEXT_SECONDARY = new Color(0x5B6A8A);
    public static final Color SUCCESS        = new Color(0x27AE60);
    public static final Color DANGER         = new Color(0xC0392B);
    public static final Color BORDER         = new Color(0xD0DAE8);
    public static final Color TABLE_HEADER   = new Color(0x1E3A5F);
    public static final Color TABLE_ALT      = new Color(0xF0F5FF);
    public static final Color BUKU_TAG       = new Color(0x1A7FBF);
    public static final Color MAJALAH_TAG    = new Color(0x8E44AD);

    // ── Font ──────────────────────────────────────────────────
    public static final Font FONT_TITLE      = new Font("Segoe UI", Font.BOLD,  24);
    public static final Font FONT_SUBTITLE   = new Font("Segoe UI", Font.BOLD,  14);
    public static final Font FONT_BODY       = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL      = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_BUTTON     = new Font("Segoe UI", Font.BOLD,  13);
    public static final Font FONT_TABLE_HDR  = new Font("Segoe UI", Font.BOLD,  12);
    public static final Font FONT_TABLE_CELL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_LABEL      = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_INPUT      = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_LOGO       = new Font("Serif",    Font.BOLD,  26);

    // ── Dimensi ───────────────────────────────────────────────
    public static final int BTN_HEIGHT   = 38;
    public static final int INPUT_HEIGHT = 34;

    // ══════════════════════════════════════════════════════════
    //  FACTORY METHODS — Komponen Bergaya
    // ══════════════════════════════════════════════════════════

    /** Tombol utama berwarna amber/gold. */
    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(ACCENT);
        btn.setForeground(TEXT_PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(ACCENT_DARK); }
            public void mouseExited (java.awt.event.MouseEvent e) { btn.setBackground(ACCENT); }
        });
        return btn;
    }

    /** Tombol sekunder bergaya outline. */
    public static JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(SURFACE);
        btn.setForeground(PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(PRIMARY_LIGHT, 1, true));
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(SURFACE_ALT); }
            public void mouseExited (java.awt.event.MouseEvent e) { btn.setBackground(SURFACE); }
        });
        return btn;
    }

    /** Tombol bahaya berwarna merah. */
    public static JButton createDangerButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(DANGER);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        Color darker = DANGER.darker();
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(darker); }
            public void mouseExited (java.awt.event.MouseEvent e) { btn.setBackground(DANGER); }
        });
        return btn;
    }

    /** JTextField dengan border dan padding bergaya. */
    public static JTextField createTextField(int columns) {
        JTextField tf = new JTextField(columns);
        tf.setFont(FONT_INPUT);
        tf.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(4, 10, 4, 10)
        ));
        tf.setPreferredSize(new Dimension(tf.getPreferredSize().width, INPUT_HEIGHT));
        return tf;
    }

    /** JPasswordField dengan border dan padding bergaya. */
    public static JPasswordField createPasswordField(int columns) {
        JPasswordField pf = new JPasswordField(columns);
        pf.setFont(FONT_INPUT);
        pf.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(4, 10, 4, 10)
        ));
        pf.setPreferredSize(new Dimension(pf.getPreferredSize().width, INPUT_HEIGHT));
        return pf;
    }

    /** Panel kartu putih dengan border tipis. */
    public static JPanel createCard() {
        JPanel p = new JPanel();
        p.setBackground(SURFACE);
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(20, 24, 20, 24)
        ));
        return p;
    }

    /** Menerapkan Look & Feel Nimbus (atau System jika tidak ada). */
    public static void applyLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        UIManager.put("Table.font",             FONT_TABLE_CELL);
        UIManager.put("TableHeader.font",       FONT_TABLE_HDR);
        UIManager.put("Label.font",             FONT_LABEL);
        UIManager.put("TextField.font",         FONT_INPUT);
        UIManager.put("Button.font",            FONT_BUTTON);
        UIManager.put("OptionPane.messageFont", FONT_BODY);
        UIManager.put("OptionPane.buttonFont",  FONT_BUTTON);
    }
}
