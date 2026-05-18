/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author HP
 */
public abstract class ItemPerpustakaan {
    private int id;
    private String judul;
    private int tahunTerbit;
    
    public ItemPerpustakaan() {}
    
    public ItemPerpustakaan(int id, String judul, int tahunTerbit){
        this.id = id;
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
    }
    
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    
    public String getJudul() {return judul;}
    public void setJudul(String judul) {this.judul = judul;}
    
    public int getTahunTerbit() {return tahunTerbit;}
    public void setTshunTerbit(int tahunTerbit) {this.tahunTerbit = tahunTerbit;}
    
    public abstract String getTipe();
    
    @Override
    public String toString(){
        return "[" + getTipe() + "] " + judul + " (" + tahunTerbit + ")";
    }
}
