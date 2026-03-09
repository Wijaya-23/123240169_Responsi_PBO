/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package festivalmusik;
import festivalmusik.aturan.Member;
import festivalmusik.performers.Soloist;
import festivalmusik.performers.band;
import exception.InvalidMemberException;
 
public class FestivalMusik {
    public static void startAudition(Member m){
        System.out.println("--- Memulai Sesi: " + m.getName() + " ---");
        m.performSoundcheck();
        
        try {
            m.validateCrew();
            System.out.println("Status: Lolos Validasi.");
        } catch (InvalidMemberException e) {
            System.err.println("Status: Diskualifikasi - " + e.getMessage());
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Member m1 = new Soloist("Afgan", 2);
        Member m2 = new band("Coldplay", 5);
        Member m3 = new Soloist("Isyana", 10); 

        startAudition(m1);
        startAudition(m2);
        startAudition(m3);
    }
    
}
