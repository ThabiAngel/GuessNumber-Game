/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package guessnumber;

import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class GuessNumber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Pick a random number between 1 and 10. 
        Random random = new Random();
        int secretNumber = random.nextInt(10) + 1;

        // A Scanner object is used to get user input.
        Scanner scanner = new Scanner(System.in);
        int guess;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 10.");

        // 2. Ask the user to guess the number using a do-while loop to repeatedly ask for a guess.
        do {
            System.out.print("Enter your guess: ");

            guess = scanner.nextInt();

            // 3. If the guess is wrong, tell them "Try again!" and ask again.
            if (guess != secretNumber) {
                System.out.println("Try again!");
            }

        } while (guess != secretNumber); // 4. Keep looping until the user guesses the correct number.

        // 5. When the user guesses correctly, end loop.
        System.out.println("Congratulations! You guessed it!");

        // Close the scanner to release system resources.
        scanner.close();
    }
    
}
