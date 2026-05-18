/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author HP
 */
public class Majalah extends ItemPerpustakaan implements Pinjamable{
    private String edisi;
    private String penerbit;
    private boolean dipinjam;
    
    public Majalah(){
        super();
        this.dipinjam = false;
    }
    
    public Majalah(int id, String judul, int tahunTerbit, String edisi, String penerbit){
        super(id, judul, tahunTerbit);
        this.edisi = edisi;
        this.penerbit = penerbit;
        this.dipinjam = false;
    }
    
    public String getEdisi() {return edisi;}
    public void setEdisi(String edisi) {this.edisi = edisi;}
    
    public String getPenerbit() {return penerbit;}
    public void setPenerbit(String penerbit) {this.penerbit = penerbit;}
    
    public boolean isDipinjam() {return dipinjam;}
    public void setDipinjam(boolean dipinjam) {this.dipinjam = dipinjam;}
    
    @Override
    public String getTipe() {return "Majalah";}
    
    @Override
    public boolean pinjam(){
        if(!dipinjam){
            dipinjam = true;
            return true;
        }
        return false;
    }
    
    @Override
    public boolean kembalikan(){
        if(dipinjam){
            dipinjam = false;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString(){
        return super.toString() + " | Edisi: " + edisi + " | Penerbit: " + penerbit;
    }
}
