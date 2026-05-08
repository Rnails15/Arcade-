/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arcade;

public class Cards {
    private int tickets;
    private int credits; 
    private final int id; 
    private static int cards =0001;
    
    public Cards(int credits){
        this.credits = credits; 
        id = cards++;
        tickets = 0; 
    }
    
    public Cards(){
        this.credits =0; 
        id = cards++;
        tickets = 0; 
    }
    
    public String toString(){
           return "Card #"+ id + " Credits: " +credits + " Tickets: "+tickets;
    }
    
    public int getTickets() {return tickets; }
    
    public int getCredits() {return credits; }
    
    public int getID() {return id; }
    
    public void setTickets(int tickets) {this.tickets = tickets; }
    
    public void setCredits(int credits) {this.credits = credits;}
      
    
}
