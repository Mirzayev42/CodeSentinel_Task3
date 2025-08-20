package com.codesentinel.numberguessing;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    private int secretNumber;
    private int maxAttempts;

    public NumberGuessingGame(int maxAttempts) {
        this.maxAttempts = maxAttempts;
        Random random = new Random();
        this.secretNumber = random.nextInt(100) + 1;
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        int attempts = 0;
        boolean guessedCorrectly = false;

        System.out.println("<Welcome to the Number Guessing Game!>");
        System.out.println("I have selected a number between 1 and 100. Can you guess it?");

        while (attempts < maxAttempts) {
            System.out.println("<Enter your guess:> ");
            int userGuess = sc.nextInt();
            attempts++;

            if (userGuess == secretNumber) {
                guessedCorrectly = true;
                break;
            } else if (userGuess < secretNumber) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }
            System.out.println("Attempts left: " + (maxAttempts - attempts));
            System.out.println("--------------------");

        }
        if (guessedCorrectly) {
            System.out.println("Congratulations! You guessed the number " + secretNumber + " in " + attempts + " attempts.");
        } else {
            System.out.println("Sorry! You've used all attempts. The number was " + secretNumber + ".");
        }
        sc.close();
    }
}
