
package com.oasisinfobyte.numberguessing;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalRounds = 0;
        int totalScore = 0;

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        boolean playAgain = true;

        while (playAgain) {

            int secretNumber = random.nextInt(100) + 1;
            int attempts = 7;
            boolean guessedCorrectly = false;

            totalRounds++;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have 7 attempts.");

            for (int i = 1; i <= attempts; i++) {

                System.out.print("\nAttempt " + i + ": Enter your guess: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid integer.");
                    scanner.next();
                    i--;
                    continue;
                }

                int guess = scanner.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number between 1 and 100.");
                    i--;
                    continue;
                }

                if (guess == secretNumber) {
                    System.out.println("Congratulations! Correct guess.");
                    guessedCorrectly = true;

                    int points = (attempts - i + 1) * 10;
                    totalScore += points;

                    System.out.println("You earned " + points + " points.");
                    break;

                } else if (guess < secretNumber) {
                    System.out.println("Too Low! Try a higher number.");

                } else {
                    System.out.println("Too High! Try a lower number.");
                }

                System.out.println("Attempts remaining: " + (attempts - i));
            }

            if (!guessedCorrectly) {
                System.out.println("\nGame Over!");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.println("\nTotal Rounds: " + totalRounds);
            System.out.println("Total Score: " + totalScore);

            System.out.print("\nDo you want to play again? (yes/no): ");

            String answer = scanner.next();

            playAgain = answer.equalsIgnoreCase("yes");
        }

        System.out.println("\nThank you for playing!");
        System.out.println("Final Score: " + totalScore);

        scanner.close();
    }
}
