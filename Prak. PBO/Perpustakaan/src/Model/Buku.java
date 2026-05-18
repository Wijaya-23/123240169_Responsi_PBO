/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author HP
 */
public class Buku extends ItemPerpustakaan implements Pinjamable{
    private String  pengarang;
    private String  isbn;
    private boolean dipinjam;

    public Buku() {
        super();
        this.dipinjam = false;
    }

    public Buku(int id, String judul, int tahunTerbit, String pengarang, String isbn) {
        super(id, judul, tahunTerbit);
        this.pengarang = pengarang;
        this.isbn      = isbn;
        this.dipinjam  = false;
    }

    // ── Getter & Setter ───────────────────────────────────────
    public String  getPengarang()                  { return pengarang; }
    public void    setPengarang(String pengarang)  { this.pengarang = pengarang; }

    public String  getIsbn()             { return isbn; }
    public void    setIsbn(String isbn)  { this.isbn = isbn; }

    public boolean isDipinjam()                   { return dipinjam; }
    public void    setDipinjam(boolean dipinjam)  { this.dipinjam = dipinjam; }

    @Override
    public String getTipe() { return "Buku"; }

    // ── Implementasi Pinjamable ───────────────────────────────
    @Override
    public boolean pinjam() {
        if (!dipinjam) { dipinjam = true;  return true; }
        return false;
    }

    @Override
    public boolean kembalikan() {
        if (dipinjam)  { dipinjam = false; return true; }
        return false;
    }

    @Override
    public String toString() {
        return super.toString()
            + " | Pengarang: " + pengarang
            + " | ISBN: "      + isbn;
    }
}
