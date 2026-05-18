/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.Buku;
import Model.Majalah;
import util.UITheme;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 *
 * @author HP
 */
public class FormDialog extends JDialog{
    // ── Tipe mode dialog ──────────────────────────────────────
    public enum Tipe { BUKU, MAJALAH }

    private final Tipe tipe;

    // ── Field bersama ─────────────────────────────────────────
    private JTextField tfJudul;
    private JTextField tfTahunTerbit;

    // ── Field khusus Buku ─────────────────────────────────────
    private JTextField tfPengarang;
    private JTextField tfIsbn;

    // ── Field khusus Majalah ──────────────────────────────────
    private JTextField tfEdisi;
    private JTextField tfPenerbit;

    // ── Tombol ────────────────────────────────────────────────
    private JButton btnSimpan;
    private JButton btnBatal;

    private boolean konfirmasi = false;

    // ══════════════════════════════════════════════════════════
    //  Konstruktor
    // ══════════════════════════════════════════════════════════

    public FormDialog(Frame parent, String judul) {
        super(parent, judul, true);
        this.tipe = judulKeTipe(judul);
        initUI();
    }

    /** Menentukan tipe berdasarkan judul dialog ("Buku" / "Majalah"). */
    private Tipe judulKeTipe(String judul) {
        return judul.toLowerCase().contains("majalah") ? Tipe.MAJALAH : Tipe.BUKU;
    }

    // ══════════════════════════════════════════════════════════
    //  Inisialisasi UI
    // ══════════════════════════════════════════════════════════

    private void initUI() {
        setSize(440, tipe == Tipe.BUKU ? 400 : 400);
        setResizable(false);
        setLocationRelativeTo(getParent());
        getContentPane().setBackground(UITheme.BACKGROUND);
        setLayout(new BorderLayout());

        add(buildHeader(), BorderLayout.NORTH);
        add(buildForm(),   BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
    }

    // ── Header berwarna ───────────────────────────────────────
    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.PRIMARY);
        panel.setPreferredSize(new Dimension(440, 60));
        panel.setBorder(new EmptyBorder(14, 24, 14, 24));

        String ikon = tipe == Tipe.BUKU ? "📖" : "📰";
        JLabel lbl  = new JLabel(ikon + "  " + getTitle());
        lbl.setFont(UITheme.FONT_SUBTITLE);
        lbl.setForeground(UITheme.ACCENT);

        panel.add(lbl);
        return panel;
    }

    // ── Form fields ───────────────────────────────────────────
    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.BACKGROUND);
        form.setBorder(new EmptyBorder(20, 32, 16, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx   = 0;

        int baris = 0;

        // ── Judul ──────────────────────────────────────────
        baris = tambahField(form, gbc, baris, "Judul *",
            tfJudul = UITheme.createTextField(20), null);

        // ── Tahun Terbit ───────────────────────────────────
        tfTahunTerbit = UITheme.createTextField(20);
        tfTahunTerbit.setToolTipText("Contoh: 2024");
        baris = tambahField(form, gbc, baris, "Tahun Terbit *", tfTahunTerbit, null);

        // ── Field spesifik tipe ────────────────────────────
        if (tipe == Tipe.BUKU) {
            baris = tambahField(form, gbc, baris, "Pengarang *",
                tfPengarang = UITheme.createTextField(20), null);
            tambahField(form, gbc, baris, "ISBN *",
                tfIsbn = UITheme.createTextField(20), "Contoh: 978-602-0855-45-3");
        } else {
            baris = tambahField(form, gbc, baris, "Edisi *",
                tfEdisi = UITheme.createTextField(20), "Contoh: Vol. 22 No. 3");
            tambahField(form, gbc, baris, "Penerbit *",
                tfPenerbit = UITheme.createTextField(20), null);
        }

        return form;
    }

    /**
     * Helper: menambahkan pasangan label + field ke form.
     * Mengembalikan indeks baris berikutnya.
     */
    private int tambahField(JPanel form, GridBagConstraints gbc,
                             int baris, String labelTeks,
                             JTextField field, String tooltip) {
        // Label
        JLabel lbl = new JLabel(labelTeks);
        lbl.setFont(UITheme.FONT_LABEL);
        lbl.setForeground(UITheme.TEXT_SECONDARY);
        gbc.gridy = baris++; gbc.insets = new Insets(8, 0, 2, 0);
        form.add(lbl, gbc);

        // Field
        if (tooltip != null) field.setToolTipText(tooltip);
        gbc.gridy = baris++; gbc.insets = new Insets(0, 0, 4, 0);
        form.add(field, gbc);

        return baris;
    }

    // ── Footer tombol ─────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        panel.setBackground(UITheme.SURFACE_ALT);
        panel.setBorder(new MatteBorder(1, 0, 0, 0, UITheme.BORDER));

        btnBatal  = UITheme.createSecondaryButton("Batal");
        btnSimpan = UITheme.createPrimaryButton("Simpan");

        btnBatal.setPreferredSize(new Dimension(100, UITheme.BTN_HEIGHT));
        btnSimpan.setPreferredSize(new Dimension(100, UITheme.BTN_HEIGHT));

        btnBatal.addActionListener(e -> dispose());
        btnSimpan.addActionListener(e -> onSimpan());

        panel.add(btnBatal);
        panel.add(btnSimpan);
        return panel;
    }

    // ── Validasi & simpan ─────────────────────────────────────
    private void onSimpan() {
        // Cek field bersama
        if (tfJudul.getText().trim().isEmpty() ||
            tfTahunTerbit.getText().trim().isEmpty()) {
            tampilkanError("Field Judul dan Tahun Terbit tidak boleh kosong!");
            return;
        }

        // Cek field spesifik
        if (tipe == Tipe.BUKU) {
            if (tfPengarang.getText().trim().isEmpty() || tfIsbn.getText().trim().isEmpty()) {
                tampilkanError("Semua field Buku harus diisi!");
                return;
            }
        } else {
            if (tfEdisi.getText().trim().isEmpty() || tfPenerbit.getText().trim().isEmpty()) {
                tampilkanError("Semua field Majalah harus diisi!");
                return;
            }
        }

        // Validasi tahun
        try {
            int tahun = Integer.parseInt(tfTahunTerbit.getText().trim());
            if (tahun < 1000 || tahun > 9999) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            tampilkanError("Tahun terbit harus berupa angka 4 digit yang valid!");
            return;
        }

        konfirmasi = true;
        dispose();
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Validasi Gagal",
            JOptionPane.WARNING_MESSAGE);
    }

    // ══════════════════════════════════════════════════════════
    //  API untuk Controller
    // ══════════════════════════════════════════════════════════

    /** Mengisi form dengan data Buku yang sudah ada (mode Edit). */
    public void populatiBuku(Buku b) {
        tfJudul.setText(b.getJudul());
        tfTahunTerbit.setText(String.valueOf(b.getTahunTerbit()));
        tfPengarang.setText(b.getPengarang());
        tfIsbn.setText(b.getIsbn());
    }

    /** Mengisi form dengan data Majalah yang sudah ada (mode Edit). */
    public void populatiMajalah(Majalah m) {
        tfJudul.setText(m.getJudul());
        tfTahunTerbit.setText(String.valueOf(m.getTahunTerbit()));
        tfEdisi.setText(m.getEdisi());
        tfPenerbit.setText(m.getPenerbit());
    }

    /** Membuat objek Buku dari data yang diinput. */
    public Buku getBuku() {
        return new Buku(
            0,
            tfJudul.getText().trim(),
            Integer.parseInt(tfTahunTerbit.getText().trim()),
            tfPengarang.getText().trim(),
            tfIsbn.getText().trim()
        );
    }

    /** Membuat objek Majalah dari data yang diinput. */
    public Majalah getMajalah() {
        return new Majalah(
            0,
            tfJudul.getText().trim(),
            Integer.parseInt(tfTahunTerbit.getText().trim()),
            tfEdisi.getText().trim(),
            tfPenerbit.getText().trim()
        );
    }

    public boolean isKonfirmasi() { return konfirmasi; }
    public Tipe    getTipe()      { return tipe; }
}
