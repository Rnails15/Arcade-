/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arcade;

import java.util.Scanner; 
/**
 *
 * @author rnails
 */
public class Terminal {
         private Cards card; 
         private Cards other; 
         Scanner sc = new Scanner(System.in);
         
         //instantiating prizes
         private Prize dodads = new Prize("Trinkets     ", 10, 10); 
         private Prize plushy = new Prize("Plush Toys   ", 50, 10);
         private Prize stuff = new Prize("Stuff Animals", 100, 10);
         private Prize elect = new Prize("Electronics  ", 200, 10); 
         private Prize[] stock = {dodads, plushy, stuff, elect} ; 
          
         //instantiating games
         private Game randticks = new Game("Win Random Tickets Game  ", 2);
         private Game skeet = new Game("Skeet Ball Game         ", 1);
         private Game hoops = new Game("Hot Shot Hoops  Game    ", 2); 
         private Game race = new Game("Cruisin Blast Game       ", 3);
         private Game[] narcade = {randticks, skeet, hoops, race};
         
          //constructor
          public Terminal(Cards card, Cards other){
                this.card = card; 
                this.other  = other;
            } 
          
            public Terminal(Cards card){
                this.card = card; 
                this.other  = null;
            }  
          
          public void inventory(){ // print prize catalog
              int i = 0;
              System.out.println("");
              System.out.println("              Prizes     ");
              System.out.println("--------------------------------------------");
              for (Prize prize: stock) 
                    System.out.println((++i) +  ". " + prize);
          }
          
           // prints out menu arcade options, returns selection  
          public int menu(){  
              getBalance();
              System.out.println("");
              System.out.println("           Menu       ");
              System.out.println("=====================");
              System.out.println();
              System.out.println("1. Check Card Balance");
              System.out.println("2. Load Card");
              System.out.println("3. Balance Transfer");
              System.out.println("4. Purchase Prize");
              System.out.println("5. Play Games");
              System.out.println("6. Exit");
              System.out.println("");
              System.out.print("Please enter your selection: ");
              int choice = sc.nextInt();
              sc.nextLine();
              
             return choice; 
              }
             
          public void getBalance(){
                   System.out.println("");
                   System.out.println(card);
          }
          
          // transfers credit and tickets from one card to another card
          public void transfer(){
                   System.out.println("");
                   if (other == null) {
                       System.out.println("Unable to transfer without another card");
                       return; 
                   }
                   System.out.println(card);
                   System.out.println(other);
                   int credits = other.getCredits(); 
                   int tickets = other.getTickets();
                   other.setCredits(credits + card.getCredits());
                   other.setTickets(tickets + card.getTickets());
                   card.setCredits(0); 
                   card.setTickets(0);
                   System.out.println(card);
                   System.out.println(other);
          }
          
          // selects and buys prizes 
          public void buyprize(){
                     int choice = -1; 
                     while (choice !=5){
                     System.out.println("");
                      Scanner sc = new Scanner(System.in); 
                      inventory(); 
                      System.out.println("5. Cancel and Exit");
                      System.out.println("");
                      System.out.print("Please enter the number of your choice: ");
                      choice = sc.nextInt();
                      sc.nextLine(); 
                       
                      switch (choice){ 
                          case 1: 
                             stock[choice-1].buy(card); 
                             break;
                          case 2: 
                             stock[choice-1].buy(card); 
                             break;
                          case 3: 
                             stock[choice-1].buy(card); 
                             break;
                           case 4: 
                             stock[choice-1].buy(card); 
                             break;  
                           default:
                               System.out.println("");
                               return; 
                      }
                   }
          }   
          
          // buys credits and reloads card
          public void load(){
                      System.out.println("");
                       System.out.println(card);
                       int credits = card.getCredits();
                       System.out.print("How much money would you like to add? ");
                       int cash = sc.nextInt(); 
                       sc.nextLine(); 
                       card.setCredits(credits+ 2*cash);
                       
                       System.out.println("New Balace:");
                       System.out.println(card);
          }
          
          // selects and plays games 
          public void gamemenu(){
                    System.out.println("");
                   int choice =0; 
                   do {
                        int i = 0;
                        System.out.println("              Nails Arcade      ");
                        System.out.println("--------------------------------------------");
                        for (Game game: narcade) 
                              System.out.println((++i) +  ". " + game);
                       System.out.println("5. Exit");
                       System.out.println();
                       System.out.print("Please enter your selection: ");
                       choice = sc.nextInt(); 
                       if (choice == 5) break;
                       switch(choice){    // plays games 
                           case 1: 
                               narcade[choice-1].play(card);
                               break;
                           
                           case 2: 
                               narcade[choice-1].play(card);
                               break;
                               
                            case 3: 
                               narcade[choice-1].play(card);
                               break;
                               
                            case 4: 
                               narcade[choice-1].play(card);
                               break;
                            default:
                               choice = 5;
                       }
                       System.out.println("");
                   }while (choice !=5); 
           
          }
          
             // console menu and selection - driving the 
            public void fun(){  
              int choice =0; 
               while (choice != 6){
                    choice = menu(); 
                        switch (choice){
                            case 1: 
                                System.out.println("");
                                getBalance();
                                System.out.println("");
                                break;
                            case 2: 
                                load();
                                break; 
                            case 3: 
                                transfer();
                                break;
                            case 4: 
                                buyprize();
                                break;
                           case 5: 
                                gamemenu();
                                break;
                           default:
                                System.out.println("");
                                System.out.println(" Thank you for visiting Nails Arcade!!");
                                choice = 6;
                                System.out.println("");
                                return;
                             }
                        System.out.println("");
                       }
            
            }
}
