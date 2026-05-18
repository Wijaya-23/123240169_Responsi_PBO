/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class ItemDAO {
    public List<Buku> getAllBuku() {
        List<Buku> list = new ArrayList<>();
        String sql = "SELECT * FROM buku ORDER BY id";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement  stmt = conn.createStatement();
             ResultSet  rs   = stmt.executeQuery(sql)) {

            while (rs.next()) list.add(mapBuku(rs));

        } catch (SQLException e) {
            System.err.println("[ItemDAO] getAllBuku error: " + e.getMessage());
        }
        return list;
    }

    /**
     * Mengambil seluruh data majalah dari database.
     *
     * @return List berisi objek {@link Majalah}, kosong jika tidak ada data.
     */
    public List<Majalah> getAllMajalah() {
        List<Majalah> list = new ArrayList<>();
        String sql = "SELECT * FROM majalah ORDER BY id";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement  stmt = conn.createStatement();
             ResultSet  rs   = stmt.executeQuery(sql)) {

            while (rs.next()) list.add(mapMajalah(rs));

        } catch (SQLException e) {
            System.err.println("[ItemDAO] getAllMajalah error: " + e.getMessage());
        }
        return list;
    }

    /**
     * Mengambil semua item (buku + majalah) sekaligus.
     *
     * @return List berisi {@link ItemPerpustakaan} (campuran Buku & Majalah).
     */
    public List<ItemPerpustakaan> getAllItems() {
        List<ItemPerpustakaan> all = new ArrayList<>();
        all.addAll(getAllBuku());
        all.addAll(getAllMajalah());
        return all;
    }

    // ── SEARCH ────────────────────────────────────────────────

    /**
     * Mencari buku berdasarkan kata kunci pada kolom judul atau pengarang.
     *
     * @param keyword kata kunci pencarian
     * @return List hasil pencarian buku.
     */
    public List<Buku> searchBuku(String keyword) {
        List<Buku> list = new ArrayList<>();
        String sql = "SELECT * FROM buku WHERE judul LIKE ? OR pengarang LIKE ? ORDER BY id";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapBuku(rs));

        } catch (SQLException e) {
            System.err.println("[ItemDAO] searchBuku error: " + e.getMessage());
        }
        return list;
    }

    /**
     * Mencari majalah berdasarkan kata kunci pada kolom judul atau penerbit.
     *
     * @param keyword kata kunci pencarian
     * @return List hasil pencarian majalah.
     */
    public List<Majalah> searchMajalah(String keyword) {
        List<Majalah> list = new ArrayList<>();
        String sql = "SELECT * FROM majalah WHERE judul LIKE ? OR penerbit LIKE ? ORDER BY id";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapMajalah(rs));

        } catch (SQLException e) {
            System.err.println("[ItemDAO] searchMajalah error: " + e.getMessage());
        }
        return list;
    }

    /**
     * Mencari semua item (buku + majalah) berdasarkan kata kunci.
     *
     * @param keyword kata kunci pencarian
     * @return List campuran hasil pencarian.
     */
    public List<ItemPerpustakaan> searchAll(String keyword) {
        List<ItemPerpustakaan> hasil = new ArrayList<>();
        hasil.addAll(searchBuku(keyword));
        hasil.addAll(searchMajalah(keyword));
        return hasil;
    }

    // ══════════════════════════════════════════════════════════
    //  CREATE — Tambah data
    // ══════════════════════════════════════════════════════════

    /**
     * Menyimpan data buku baru ke database.
     * ID buku akan di-generate otomatis oleh database dan
     * di-set kembali ke objek {@code buku}.
     *
     * @param buku objek Buku yang akan disimpan
     * @return {@code true} jika berhasil disimpan
     */
    public boolean insertBuku(Buku buku) {
        String sql = "INSERT INTO buku (judul, tahun_terbit, pengarang, isbn) VALUES (?, ?, ?, ?)";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, buku.getJudul());
            ps.setInt   (2, buku.getTahunTerbit());
            ps.setString(3, buku.getPengarang());
            ps.setString(4, buku.getIsbn());

            if (ps.executeUpdate() > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) buku.setId(keys.getInt(1));
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[ItemDAO] insertBuku error: " + e.getMessage());
        }
        return false;
    }

    /**
     * Menyimpan data majalah baru ke database.
     * ID majalah akan di-generate otomatis oleh database dan
     * di-set kembali ke objek {@code majalah}.
     *
     * @param majalah objek Majalah yang akan disimpan
     * @return {@code true} jika berhasil disimpan
     */
    public boolean insertMajalah(Majalah majalah) {
        String sql = "INSERT INTO majalah (judul, tahun_terbit, edisi, penerbit) VALUES (?, ?, ?, ?)";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, majalah.getJudul());
            ps.setInt   (2, majalah.getTahunTerbit());
            ps.setString(3, majalah.getEdisi());
            ps.setString(4, majalah.getPenerbit());

            if (ps.executeUpdate() > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) majalah.setId(keys.getInt(1));
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[ItemDAO] insertMajalah error: " + e.getMessage());
        }
        return false;
    }

    // ══════════════════════════════════════════════════════════
    //  UPDATE — Perbarui data
    // ══════════════════════════════════════════════════════════

    /**
     * Memperbarui data buku yang sudah ada berdasarkan ID-nya.
     *
     * @param buku objek Buku dengan data terbaru (ID harus valid)
     * @return {@code true} jika berhasil diperbarui
     */
    public boolean updateBuku(Buku buku) {
        String sql = "UPDATE buku SET judul=?, tahun_terbit=?, pengarang=?, isbn=? WHERE id=?";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.getJudul());
            ps.setInt   (2, buku.getTahunTerbit());
            ps.setString(3, buku.getPengarang());
            ps.setString(4, buku.getIsbn());
            ps.setInt   (5, buku.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[ItemDAO] updateBuku error: " + e.getMessage());
        }
        return false;
    }

    /**
     * Memperbarui data majalah yang sudah ada berdasarkan ID-nya.
     *
     * @param majalah objek Majalah dengan data terbaru (ID harus valid)
     * @return {@code true} jika berhasil diperbarui
     */
    public boolean updateMajalah(Majalah majalah) {
        String sql = "UPDATE majalah SET judul=?, tahun_terbit=?, edisi=?, penerbit=? WHERE id=?";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, majalah.getJudul());
            ps.setInt   (2, majalah.getTahunTerbit());
            ps.setString(3, majalah.getEdisi());
            ps.setString(4, majalah.getPenerbit());
            ps.setInt   (5, majalah.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[ItemDAO] updateMajalah error: " + e.getMessage());
        }
        return false;
    }

    // ══════════════════════════════════════════════════════════
    //  DELETE — Hapus data
    // ══════════════════════════════════════════════════════════

    /**
     * Menghapus buku berdasarkan ID.
     *
     * @param id ID buku yang akan dihapus
     * @return {@code true} jika berhasil dihapus
     */
    public boolean deleteBuku(int id) {
        return deleteById("buku", id);
    }

    /**
     * Menghapus majalah berdasarkan ID.
     *
     * @param id ID majalah yang akan dihapus
     * @return {@code true} jika berhasil dihapus
     */
    public boolean deleteMajalah(int id) {
        return deleteById("majalah", id);
    }

    /** Helper: hapus baris dari tabel manapun berdasarkan ID. */
    private boolean deleteById(String tabel, int id) {
        String sql = "DELETE FROM " + tabel + " WHERE id = ?";

        try (Connection      conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[ItemDAO] deleteById(" + tabel + ") error: " + e.getMessage());
        }
        return false;
    }

    // ══════════════════════════════════════════════════════════
    //  INISIALISASI TABEL
    // ══════════════════════════════════════════════════════════

    /**
     * Membuat tabel {@code buku} dan {@code majalah} jika belum ada.
     * Aman dipanggil berulang kali (idempoten).
     */
    public static void initTables() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement  stmt = conn.createStatement()) {

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS buku (" +
                "  id           INT AUTO_INCREMENT PRIMARY KEY," +
                "  judul        VARCHAR(200) NOT NULL," +
                "  tahun_terbit INT          NOT NULL," +
                "  pengarang    VARCHAR(100) NOT NULL," +
                "  isbn         VARCHAR(20)  NOT NULL," +
                "  dipinjam     TINYINT(1)   NOT NULL DEFAULT 0," +
                "  created_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4"
            );

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS majalah (" +
                "  id           INT AUTO_INCREMENT PRIMARY KEY," +
                "  judul        VARCHAR(200) NOT NULL," +
                "  tahun_terbit INT          NOT NULL," +
                "  edisi        VARCHAR(50)  NOT NULL," +
                "  penerbit     VARCHAR(100) NOT NULL," +
                "  dipinjam     TINYINT(1)   NOT NULL DEFAULT 0," +
                "  created_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4"
            );

            System.out.println("[ItemDAO] Tabel buku & majalah siap.");

        } catch (SQLException e) {
            throw new RuntimeException("Gagal membuat tabel item: " + e.getMessage(), e);
        }
    }

    // ══════════════════════════════════════════════════════════
    //  MAPPING ResultSet → Objek
    // ══════════════════════════════════════════════════════════

    private Buku mapBuku(ResultSet rs) throws SQLException {
        Buku b = new Buku(
            rs.getInt   ("id"),
            rs.getString("judul"),
            rs.getInt   ("tahun_terbit"),
            rs.getString("pengarang"),
            rs.getString("isbn")
        );
        b.setDipinjam(rs.getBoolean("dipinjam"));
        return b;
    }

    private Majalah mapMajalah(ResultSet rs) throws SQLException {
        Majalah m = new Majalah(
            rs.getInt   ("id"),
            rs.getString("judul"),
            rs.getInt   ("tahun_terbit"),
            rs.getString("edisi"),
            rs.getString("penerbit")
        );
        m.setDipinjam(rs.getBoolean("dipinjam"));
        return m;
    }
}
