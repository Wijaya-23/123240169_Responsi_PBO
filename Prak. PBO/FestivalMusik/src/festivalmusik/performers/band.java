/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package festivalmusik.performers;
import festivalmusik.aturan.Member;
import exception.InvalidMemberException;

/**
 *
 * @author HP
 */
public class band extends Member{
    public band(String name, int totalCrew){
        super(name, totalCrew);
    }
    
    @Override
    public void validateCrew() throws InvalidMemberException{
        if(getTotalCrew() < 3){
            throw new InvalidMemberException("Band bernama " + getName() + " kekurangan anggota");
        }
    }
    
    @Override
    public void performSoundcheck(){
        System.out.println("Menyiapkan set drum, ampli gitar, dan mic untuk band " + getName());
    }
}
