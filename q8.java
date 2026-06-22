package folder1;

import java.util.Random;
import java.util.Scanner;

public class q8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char playAgain;

        System.out.println("===== Welcome to Number Guessing Game =====");

        do {
            int secretNumber = random.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("Can you guess it?");

            while (guess != secretNumber) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess < secretNumber) {
                    System.out.println("Too Low! Try again.");
                }
                else if (guess > secretNumber) {
                    System.out.println("Too High! Try again.");
                }
                else {
                    System.out.println("\n🎉 Congratulations!");
                    System.out.println("You guessed the correct number: " + secretNumber);
                    System.out.println("Total Attempts: " + attempts);
                }
            }

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = Character.toUpperCase(sc.next().charAt(0));

        } while (playAgain == 'Y');

        System.out.println("\nThank you for playing!");

        sc.close();
    }
}