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
public class Soloist extends Member {
    public Soloist(String name, int totalCrew){
        super(name, totalCrew);
    }
    
    @Override
    public void validateCrew() throws InvalidMemberException{
    if(getTotalCrew() > 3){
        throw new InvalidMemberException("Soloist " + getName() + " terlalu banyak membawa kru");
    }
    }
    
    @Override
    public void performSoundcheck(){
    System.out.println("Menyiapkan 1 mic untuk soloist bernama " + getName());
    }
}
