/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapp;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class HungerApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
        System.out.print("Hi, what is your name?");
        String name = sc.nextLine();
        
        System.out.print("Hi " + name + "What is your favourite meal? ");
        String favMeal = sc.nextLine();
        
        //Priming input => gains us entry inside the loop
        System.out.println(name+ " Are you hungry?");
        String hungry = sc.nextLine().toLowerCase();
        
        while (hungry.equals("yes")){
            System.out.println("You can take another bite of " + favMeal);
            
            System.out.println(name + " Are you still hungry?");
            hungry = sc.nextLine().toLowerCase();
        }//End of first while
        
        while (!hungry.equalsIgnoreCase("yes")&& !hungry.equalsIgnoreCase("No")){
            System.out.println("Please select either YES or No");
            System.out.println("You can take another bite of " + favMeal);
            
            System.out.println(name + " Are you still hungry?");
            hungry = sc.nextLine().toLowerCase();
        }
        
        System.out.println("You are now full");
    }
    
}
