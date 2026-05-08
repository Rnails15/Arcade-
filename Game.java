/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arcade;
import java.util.*;
/**
 *
 * @author rnails
 */
public class Game {
    private String name; 
    private int gcost; 
    private int reward; 
    
    
   public Game(String name, int gcost){
              this.name = name; 
              this.gcost = gcost; 
              this.reward = 0; 
   }
   
   public void play(Cards card){
                Random rand = new Random();
                System.out.println("Game: " + name+ "   Credits: "+gcost + "    Rewards: 0 to 200 Tickets");
                 System.out.println("");
                if (card.getCredits() < gcost) System.out.println("Unable to Play. Insufficient Credits");
                else {
                     int credits = card.getCredits(); 
                     int tickets = card.getTickets();
                     card.setCredits(credits - gcost);
                     int won = rand.nextInt(201); 
                     card.setTickets(tickets + won);
                     System.out.println("Card " + card.getID()+ "     Won " + won +" tickets" );
                     System.out.println(card);
                }
   
          }
   
   
            public String toString(){
                  return name + "\t Credits: " + gcost ;
            }
    
}
