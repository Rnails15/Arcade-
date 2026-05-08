/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arcade;

public class Prize {
    private String name; 
    private final int cost;
    private int count; 
    
    public Prize(String name, int cost, int count){
        this.name = name;
        this.cost = cost;
        this.count = count; 
    }
    
    public String getName(){return name;}
    
    public int getCost(){ return cost;}
       
    public int getCount(){return count;}
    
    public void setCount(int count) {this.count = count;}
    
    public void setName(String name){this.name = name;}
    
    public void buy(Cards card){
        int balance = card.getTickets(); 
        
        if (count <= 0) {
            System.out.println("Prizes Sold Out. Please make another selection.");
            return;
        }
        System.out.println(card);
        if (balance < cost) System.out.println("Purchase can not be made. Insufficient Tickets");
        else{
            card.setTickets(balance - cost);
            System.out.println(name+ " prize purchased.");
            System.out.println(card); 
            count--; 
        }
    }

        public String toString() {
                 return name + " prizes     \tTickets: " + cost + "\tStock: " +count; 
        }
    
}
    
 
