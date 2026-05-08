/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arcade;

import java.util.*;  
/**
 *@author rnails
 * program simulates an arcade with game card credits
 * 
 */
public class Arcade {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); 
        
        
        //instantiates cards
        Cards key = new Cards(100);
        System.out.println(key);
        System.out.println();
        Cards peele = new Cards(); 
        peele.setCredits(60);
        System.out.println(peele);
        Terminal kconsole = new Terminal(key, peele);
        Terminal pconsole = new Terminal(peele); 
        System.out.println();
        System.out.println();
         kconsole.fun();
         System.out.println("");
         pconsole.fun(); 
         }           
        
        
}
