/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Buku;
import Model.ItemDAO;
import Model.ItemPerpustakaan;
import Model.Majalah;
import Model.User;
import View.FormDialog;
import View.LoginFrame;
import View.MainFrame;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class ItemController {
    private final MainFrame mainFrame;
    private final ItemDAO   itemDAO;
    private final User      userAktif;

    /** Cache data terakhir ditampilkan — dipakai saat edit untuk cari objek. */
    private List<ItemPerpustakaan> dataAktif = new ArrayList<>();

    // ══════════════════════════════════════════════════════════
    //  Konstruktor
    // ══════════════════════════════════════════════════════════

    public ItemController(User user) {
        this.userAktif = user;
        this.mainFrame = new MainFrame(user);
        this.itemDAO   = new ItemDAO();

        pasangSemuaListener();
        muatSemuaData();
    }

    // ══════════════════════════════════════════════════════════
    //  Pemasangan Listener
    // ══════════════════════════════════════════════════════════

    private void pasangSemuaListener() {
        mainFrame.getBtnTambahBuku()   .addActionListener(e -> tambahBuku());
        mainFrame.getBtnTambahMajalah().addActionListener(e -> tambahMajalah());
        mainFrame.getBtnEdit()         .addActionListener(e -> editItem());
        mainFrame.getBtnHapus()        .addActionListener(e -> hapusItem());
        mainFrame.getBtnCari()         .addActionListener(e -> cariItem());
        mainFrame.getBtnReset()        .addActionListener(e -> resetCari());
        mainFrame.getBtnRefresh()      .addActionListener(e -> muatSemuaData());
        mainFrame.getBtnLogout()       .addActionListener(e -> logout());

        // Enter pada field pencarian memicu pencarian
        mainFrame.getTfCari().addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) cariItem();
            }
        });
    }

    // ══════════════════════════════════════════════════════════
    //  READ — Muat & Tampilkan Data
    // ══════════════════════════════════════════════════════════

    /** Memuat semua data buku dan majalah dari database dan menampilkannya. */
    private void muatSemuaData() {
        mainFrame.setStatus("Memuat data dari database...");
        dataAktif = itemDAO.getAllItems();
        mainFrame.tampilkanData(dataAktif);
    }

    // ══════════════════════════════════════════════════════════
    //  CREATE — Tambah Item Baru
    // ══════════════════════════════════════════════════════════

    private void tambahBuku() {
        FormDialog dialog = new FormDialog(mainFrame, "Tambah Buku Baru");
        dialog.setVisible(true);

        if (dialog.isKonfirmasi()) {
            Buku buku = dialog.getBuku();
            if (itemDAO.insertBuku(buku)) {
                tampilkanInfo("Buku \"" + buku.getJudul() + "\" berhasil ditambahkan.");
                muatSemuaData();
            } else {
                tampilkanError("Gagal menambahkan buku. Periksa koneksi database.");
            }
        }
    }

    private void tambahMajalah() {
        FormDialog dialog = new FormDialog(mainFrame, "Tambah Majalah Baru");
        dialog.setVisible(true);

        if (dialog.isKonfirmasi()) {
            Majalah majalah = dialog.getMajalah();
            if (itemDAO.insertMajalah(majalah)) {
                tampilkanInfo("Majalah \"" + majalah.getJudul() + "\" berhasil ditambahkan.");
                muatSemuaData();
            } else {
                tampilkanError("Gagal menambahkan majalah. Periksa koneksi database.");
            }
        }
    }

    // ══════════════════════════════════════════════════════════
    //  UPDATE — Edit Item
    // ══════════════════════════════════════════════════════════

    private void editItem() {
        int baris = mainFrame.getBarisTerpilih();
        if (baris < 0) {
            tampilkanPeringatan("Pilih item yang ingin diedit terlebih dahulu.");
            return;
        }

        int    id   = mainFrame.getIdPadaBaris(baris);
        String tipe = mainFrame.getTipePadaBaris(baris);

        if ("Buku".equals(tipe)) {
            editBuku(id);
        } else {
            editMajalah(id);
        }
    }

    private void editBuku(int id) {
        Buku target = cariBukuById(id);
        if (target == null) { tampilkanError("Data buku tidak ditemukan."); return; }

        FormDialog dialog = new FormDialog(mainFrame, "Edit Buku");
        dialog.populatiBuku(target);
        dialog.setVisible(true);

        if (dialog.isKonfirmasi()) {
            Buku diperbarui = dialog.getBuku();
            diperbarui.setId(id);
            if (itemDAO.updateBuku(diperbarui)) {
                tampilkanInfo("Buku berhasil diperbarui.");
                muatSemuaData();
            } else {
                tampilkanError("Gagal memperbarui buku.");
            }
        }
    }

    private void editMajalah(int id) {
        Majalah target = cariMajalahById(id);
        if (target == null) { tampilkanError("Data majalah tidak ditemukan."); return; }

        FormDialog dialog = new FormDialog(mainFrame, "Edit Majalah");
        dialog.populatiMajalah(target);
        dialog.setVisible(true);

        if (dialog.isKonfirmasi()) {
            Majalah diperbarui = dialog.getMajalah();
            diperbarui.setId(id);
            if (itemDAO.updateMajalah(diperbarui)) {
                tampilkanInfo("Majalah berhasil diperbarui.");
                muatSemuaData();
            } else {
                tampilkanError("Gagal memperbarui majalah.");
            }
        }
    }

    // ══════════════════════════════════════════════════════════
    //  DELETE — Hapus Item
    // ══════════════════════════════════════════════════════════

    private void hapusItem() {
        int baris = mainFrame.getBarisTerpilih();
        if (baris < 0) {
            tampilkanPeringatan("Pilih item yang ingin dihapus terlebih dahulu.");
            return;
        }

        int    id   = mainFrame.getIdPadaBaris(baris);
        String tipe = mainFrame.getTipePadaBaris(baris);

        // Dialog konfirmasi sebelum hapus
        int pilihan = JOptionPane.showConfirmDialog(mainFrame,
            "Apakah Anda yakin ingin menghapus " + tipe.toLowerCase() + " ini?\n" +
            "Tindakan ini tidak dapat dibatalkan.",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (pilihan != JOptionPane.YES_OPTION) return;

        boolean berhasil = "Buku".equals(tipe)
            ? itemDAO.deleteBuku(id)
            : itemDAO.deleteMajalah(id);

        if (berhasil) {
            tampilkanInfo(tipe + " berhasil dihapus.");
            muatSemuaData();
        } else {
            tampilkanError("Gagal menghapus " + tipe.toLowerCase() + ".");
        }
    }

    // ══════════════════════════════════════════════════════════
    //  SEARCH — Pencarian
    // ══════════════════════════════════════════════════════════

    private void cariItem() {
        String keyword = mainFrame.getKeywordCari();
        if (keyword.isEmpty()) { muatSemuaData(); return; }

        mainFrame.setStatus("Mencari \"" + keyword + "\"...");
        dataAktif = itemDAO.searchAll(keyword);
        mainFrame.tampilkanData(dataAktif);

        if (dataAktif.isEmpty()) {
            mainFrame.setStatus("Tidak ada hasil untuk \"" + keyword + "\"");
        }
    }

    private void resetCari() {
        mainFrame.bersihkanCari();
        muatSemuaData();
    }

    // ══════════════════════════════════════════════════════════
    //  LOGOUT
    // ══════════════════════════════════════════════════════════

    private void logout() {
        int pilihan = JOptionPane.showConfirmDialog(mainFrame,
            "Apakah Anda yakin ingin keluar?",
            "Konfirmasi Logout",
            JOptionPane.YES_NO_OPTION);

        if (pilihan == JOptionPane.YES_OPTION) {
            mainFrame.dispose();
            LoginFrame loginFrame = new LoginFrame();
            new AuthController(loginFrame);
            loginFrame.setVisible(true);
        }
    }

    // ══════════════════════════════════════════════════════════
    //  HELPER — Cari Objek dari Cache
    // ══════════════════════════════════════════════════════════

    private Buku cariBukuById(int id) {
        return dataAktif.stream()
            .filter(i -> i instanceof Buku && i.getId() == id)
            .map(i -> (Buku) i)
            .findFirst().orElse(null);
    }

    private Majalah cariMajalahById(int id) {
        return dataAktif.stream()
            .filter(i -> i instanceof Majalah && i.getId() == id)
            .map(i -> (Majalah) i)
            .findFirst().orElse(null);
    }

    // ══════════════════════════════════════════════════════════
    //  HELPER — Dialog Notifikasi
    // ══════════════════════════════════════════════════════════

    private void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(mainFrame, pesan, "Informasi",
            JOptionPane.INFORMATION_MESSAGE);
        mainFrame.setStatus(pesan);
    }

    private void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(mainFrame, pesan, "Peringatan",
            JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(mainFrame, pesan, "Error",
            JOptionPane.ERROR_MESSAGE);
        mainFrame.setStatus("Error: " + pesan);
    }

    // ══════════════════════════════════════════════════════════
    //  GETTER
    // ══════════════════════════════════════════════════════════

    public MainFrame getMainFrame() { return mainFrame; }
}
