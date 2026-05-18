/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.Buku;
import Model.ItemPerpustakaan;
import Model.Majalah;
import Model.User;
import util.UITheme;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

/**
 *
 * @author HP
 */
public class MainFrame {
    // ── Komponen Tabel ────────────────────────────────────────
    private JTable            tabel;
    private DefaultTableModel modelTabel;

    // ── Komponen Search ───────────────────────────────────────
    private JTextField tfCari;
    private JButton    btnCari;
    private JButton    btnReset;

    // ── Tombol CRUD ───────────────────────────────────────────
    private JButton btnTambahBuku;
    private JButton btnTambahMajalah;
    private JButton btnEdit;
    private JButton btnHapus;
    private JButton btnRefresh;

    // ── Navigasi ──────────────────────────────────────────────
    private JButton btnLogout;

    // ── Info ──────────────────────────────────────────────────
    private JLabel lblStatus;
    private JLabel lblTotalBuku;
    private JLabel lblTotalMajalah;

    private static final String[] KOLOM = {
        "ID", "Tipe", "Judul", "Tahun", "Info 1", "Info 2"
    };

    public MainFrame(User user) {
        initUI(user);
    }

    private void initUI(User user) {
        setTitle("BiblioDesk — Sistem Manajemen Perpustakaan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1020, 680);
        setMinimumSize(new Dimension(900, 580));
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BACKGROUND);
        setLayout(new BorderLayout(0, 0));

        add(buildNavBar(user), BorderLayout.NORTH);
        add(buildKonten(),     BorderLayout.CENTER);
        add(buildStatusBar(),  BorderLayout.SOUTH);
    }

    // ── Navigation Bar ────────────────────────────────────────
    private JPanel buildNavBar(User user) {
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(UITheme.PRIMARY);
        nav.setPreferredSize(new Dimension(1020, 64));
        nav.setBorder(new EmptyBorder(0, 24, 0, 24));

        JLabel logo = new JLabel("📚 BiblioDesk");
        logo.setFont(new Font("Serif", Font.BOLD, 22));
        logo.setForeground(UITheme.ACCENT);

        JPanel kanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        kanan.setOpaque(false);

        JLabel lblUser = new JLabel("👤 " + user.getNamaLengkap());
        lblUser.setFont(UITheme.FONT_BODY);
        lblUser.setForeground(new Color(0xCCDDEE));

        btnLogout = new JButton("Keluar");
        btnLogout.setFont(UITheme.FONT_SMALL);
        btnLogout.setForeground(UITheme.ACCENT);
        btnLogout.setBackground(UITheme.PRIMARY_LIGHT);
        btnLogout.setBorder(new LineBorder(UITheme.ACCENT, 1, true));
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogout.setPreferredSize(new Dimension(80, 28));

        kanan.add(lblUser);
        kanan.add(btnLogout);

        nav.add(logo,  BorderLayout.WEST);
        nav.add(kanan, BorderLayout.EAST);
        return nav;
    }

    // ── Konten Utama ──────────────────────────────────────────
    private JPanel buildKonten() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(UITheme.BACKGROUND);
        panel.setBorder(new EmptyBorder(16, 20, 12, 20));

        panel.add(buildStatsDanCari(),  BorderLayout.NORTH);
        panel.add(buildTabel(),          BorderLayout.CENTER);
        panel.add(buildTombolAksi(),     BorderLayout.SOUTH);
        return panel;
    }

    // ── Statistik & Pencarian ─────────────────────────────────
    private JPanel buildStatsDanCari() {
        JPanel panel = new JPanel(new BorderLayout(16, 0));
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(0, 60));

        // Kartu statistik
        JPanel stats = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        stats.setOpaque(false);
        lblTotalBuku    = buildKartuStat("Buku",    "0", UITheme.BUKU_TAG);
        lblTotalMajalah = buildKartuStat("Majalah", "0", UITheme.MAJALAH_TAG);
        stats.add(lblTotalBuku.getParent());
        stats.add(lblTotalMajalah.getParent());

        // Area pencarian
        JPanel cari = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        cari.setOpaque(false);
        tfCari = UITheme.createTextField(22);
        tfCari.setToolTipText("Cari judul, pengarang, atau penerbit...");
        tfCari.setPreferredSize(new Dimension(240, UITheme.INPUT_HEIGHT));
        btnCari  = UITheme.createPrimaryButton("🔍 Cari");
        btnReset = UITheme.createSecondaryButton("✕ Reset");
        btnCari.setPreferredSize(new Dimension(90, UITheme.BTN_HEIGHT));
        btnReset.setPreferredSize(new Dimension(80, UITheme.BTN_HEIGHT));
        cari.add(tfCari);
        cari.add(btnCari);
        cari.add(btnReset);

        panel.add(stats, BorderLayout.WEST);
        panel.add(cari,  BorderLayout.EAST);
        return panel;
    }

    /** Helper kartu statistik — mengembalikan JLabel nilai agar bisa diupdate. */
    private JLabel buildKartuStat(String tipe, String nilai, Color warna) {
        JPanel kartu = new JPanel();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.X_AXIS));
        kartu.setBackground(UITheme.SURFACE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(warna, 2, true),
            new EmptyBorder(6, 14, 6, 14)
        ));

        JLabel ikon  = new JLabel(tipe.equals("Buku") ? "📖" : "📰");
        ikon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));

        JLabel judul = new JLabel("  " + tipe + ": ");
        judul.setFont(UITheme.FONT_SMALL);
        judul.setForeground(UITheme.TEXT_SECONDARY);

        JLabel angka = new JLabel(nilai);
        angka.setFont(new Font("Segoe UI", Font.BOLD, 18));
        angka.setForeground(warna);

        kartu.add(ikon);
        kartu.add(judul);
        kartu.add(angka);
        return angka;
    }

    // ── Tabel Item ────────────────────────────────────────────
    private JScrollPane buildTabel() {
        modelTabel = new DefaultTableModel(KOLOM, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tabel = new JTable(modelTabel);
        tabel.setFont(UITheme.FONT_TABLE_CELL);
        tabel.setRowHeight(36);
        tabel.setShowGrid(false);
        tabel.setIntercellSpacing(new Dimension(0, 0));
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setSelectionBackground(new Color(0xD6E8FF));
        tabel.setSelectionForeground(UITheme.TEXT_PRIMARY);
        tabel.setBackground(UITheme.SURFACE);
        tabel.setFillsViewportHeight(true);

        // Header tabel
        JTableHeader header = tabel.getTableHeader();
        header.setFont(UITheme.FONT_TABLE_HDR);
        header.setBackground(UITheme.TABLE_HEADER);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));
        header.setReorderingAllowed(false);

        // Lebar kolom
        int[] lebar = {50, 80, 280, 70, 180, 180};
        for (int i = 0; i < lebar.length; i++) {
            tabel.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }

        // Renderer warna baris & badge tipe
        tabel.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean focus, int row, int col) {

                super.getTableCellRendererComponent(t, val, sel, focus, row, col);
                setBorder(new EmptyBorder(0, 10, 0, 10));

                if (!sel) {
                    setBackground(row % 2 == 0 ? UITheme.SURFACE : UITheme.TABLE_ALT);
                    setForeground(UITheme.TEXT_PRIMARY);
                }

                if (col == 1) {
                    String tipe = val != null ? val.toString() : "";
                    boolean isBuku = tipe.equals("Buku");
                    setBackground(sel ? t.getSelectionBackground()
                        : isBuku ? new Color(0xE0F0FF) : new Color(0xF5E8FF));
                    setForeground(isBuku ? UITheme.BUKU_TAG : UITheme.MAJALAH_TAG);
                    setFont(new Font("Segoe UI", Font.BOLD, 11));
                    setHorizontalAlignment(CENTER);
                } else {
                    setFont(UITheme.FONT_TABLE_CELL);
                    setHorizontalAlignment(col == 0 || col == 3 ? CENTER : LEFT);
                }
                return this;
            }
        });

        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBorder(new LineBorder(UITheme.BORDER, 1, true));
        scroll.getViewport().setBackground(UITheme.SURFACE);
        return scroll;
    }

    // ── Tombol Aksi CRUD ──────────────────────────────────────
    private JPanel buildTombolAksi() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));

        JPanel kiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        kiri.setOpaque(false);
        btnTambahBuku    = UITheme.createPrimaryButton("+ Tambah Buku");
        btnTambahMajalah = UITheme.createPrimaryButton("+ Tambah Majalah");
        kiri.add(btnTambahBuku);
        kiri.add(btnTambahMajalah);

        JPanel kanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        kanan.setOpaque(false);
        btnRefresh = UITheme.createSecondaryButton("↺ Refresh");
        btnEdit    = UITheme.createSecondaryButton("✎ Edit");
        btnHapus   = UITheme.createDangerButton("✕ Hapus");
        kanan.add(btnRefresh);
        kanan.add(btnEdit);
        kanan.add(btnHapus);

        panel.add(kiri,  BorderLayout.WEST);
        panel.add(kanan, BorderLayout.EAST);
        return panel;
    }

    // ── Status Bar ────────────────────────────────────────────
    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(UITheme.PRIMARY);
        bar.setPreferredSize(new Dimension(0, 30));
        bar.setBorder(new EmptyBorder(0, 16, 0, 16));

        lblStatus = new JLabel("Siap");
        lblStatus.setFont(UITheme.FONT_SMALL);
        lblStatus.setForeground(new Color(0xAAC4E0));

        bar.add(lblStatus, BorderLayout.WEST);
        return bar;
    }

    // ══════════════════════════════════════════════════════════
    //  API untuk Controller
    // ══════════════════════════════════════════════════════════

    /** Mengisi tabel dengan list item (campuran Buku & Majalah). */
    public void tampilkanData(List<ItemPerpustakaan> items) {
        modelTabel.setRowCount(0);
        int jmlBuku = 0, jmlMajalah = 0;

        for (ItemPerpustakaan item : items) {
            if (item instanceof Buku b) {
                modelTabel.addRow(new Object[]{
                    b.getId(), "Buku", b.getJudul(), b.getTahunTerbit(),
                    "Pengarang: " + b.getPengarang(),
                    "ISBN: "      + b.getIsbn()
                });
                jmlBuku++;
            } else if (item instanceof Majalah m) {
                modelTabel.addRow(new Object[]{
                    m.getId(), "Majalah", m.getJudul(), m.getTahunTerbit(),
                    "Edisi: "    + m.getEdisi(),
                    "Penerbit: " + m.getPenerbit()
                });
                jmlMajalah++;
            }
        }

        lblTotalBuku.setText(String.valueOf(jmlBuku));
        lblTotalMajalah.setText(String.valueOf(jmlMajalah));
        setStatus("Menampilkan " + items.size() + " item ("
            + jmlBuku + " buku, " + jmlMajalah + " majalah)");
    }

    public int    getBarisTerpilih() { return tabel.getSelectedRow(); }
    public int    getIdPadaBaris(int row) { return (int) modelTabel.getValueAt(row, 0); }
    public String getTipePadaBaris(int row) { return modelTabel.getValueAt(row, 1).toString(); }

    public void   setStatus(String msg)    { lblStatus.setText(msg); }
    public String getKeywordCari()         { return tfCari.getText().trim(); }
    public void   bersihkanCari()          { tfCari.setText(""); }

    // Getter tombol
    public JButton getBtnTambahBuku()    { return btnTambahBuku; }
    public JButton getBtnTambahMajalah() { return btnTambahMajalah; }
    public JButton getBtnEdit()          { return btnEdit; }
    public JButton getBtnHapus()         { return btnHapus; }
    public JButton getBtnRefresh()       { return btnRefresh; }
    public JButton getBtnCari()          { return btnCari; }
    public JButton getBtnReset()         { return btnReset; }
    public JButton getBtnLogout()        { return btnLogout; }
    public JTextField getTfCari()        { return tfCari; }
}
