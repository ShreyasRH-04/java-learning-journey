
package day07;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        char playAgain = 'y';
        int maxAttempts = 7;

        System.out.println("==================================");
        System.out.println("     WELCOME TO NUMBER GUESSING");
        System.out.println("==================================");

        while (playAgain == 'y') {

            int attempts = 0;
            int secretNumber = random.nextInt(100) + 1;
            boolean won = false;

            System.out.println("\nI'm thinking of a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Invalid input! Enter a number between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess == secretNumber) {

                    if (attempts <= 3) {
                        System.out.println("\nExcellent! You guessed it quickly!");
                    } else if (attempts <= 5) {
                        System.out.println("\nGood job!");
                    } else {
                        System.out.println("\nYou barely made it!");
                    }

                    System.out.println("Congratulations! You guessed the correct number!");
                    won = true;
                    break;

                } else {

                    if (guess > secretNumber) {
                        System.out.println("Too high! Try again.");
                    } else {
                        System.out.println("Too low! Try again.");
                    }

                    System.out.println("Remaining attempts: " + (maxAttempts - attempts));
                }
            }

            if (!won) {
                System.out.println("\nBetter luck next time!");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.print("\nWould you like to play again? (y/n): ");
            playAgain = Character.toLowerCase(sc.next().charAt(0));
        }

        System.out.println("\n==================================");
        System.out.println("       THANK YOU FOR PLAYING!");
        System.out.println("==================================");

        sc.close();
    }
}