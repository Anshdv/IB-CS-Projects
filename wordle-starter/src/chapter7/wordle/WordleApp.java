package chapter7.wordle;

import java.util.Scanner;

/**
 * Plays one Wordle game in the console
 * This is the only class that reads the keyboard or prints to the screen
 *
 * @author Ansh
 */
public class WordleApp
{
    /**
     * Starts a game, reads guesses until it is over, and prints the result
     *
     * @param args not used
     */
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        Game game = new Game();

        printWelcome();

        while (!game.isOver())
        {
            String word = askForGuess(keyboard, game);

            if (word.length() != 5)
            {
                System.out.println("Please enter a five-letter word.");
                System.out.println();
                continue;
            }

            char[] clues = game.guess(word);
            printGuess(word, clues);
        }

        printEnding(game);
        keyboard.close();
    }

    /**
     * Prints the title and what the clues mean
     */
    private static void printWelcome()
    {
        System.out.println("WORDLE  -  six guesses, five letters.");
        System.out.println();
        System.out.println("G = right letter, right place.  Y = right letter, wrong place.");
        System.out.println();
    }

    /**
     * Asks for the next guess and reads one line from the keyboard
     *
     * @param keyboard where the guess is read from
     * @param game the game being played, used to number the guess
     * @return the line the player typed, trimmed and in capitals
     */
    private static String askForGuess(Scanner keyboard, Game game)
    {
        int guessNumber = game.getGuessCount() + 1;
        int guessesAllowed = game.getGuessCount() + game.guessesLeft();
        System.out.print("Guess " + guessNumber + " of " + guessesAllowed + ": ");
        return keyboard.nextLine().trim().toUpperCase();
    }

    /**
     * Prints the guess with its clues lined up underneath
     *
     * @param word the guess that was just scored
     * @param clues the clues for that guess
     */
    private static void printGuess(String word, char[] clues)
    {
        System.out.println();
        System.out.println("   " + word);
        System.out.println("   " + new String(clues));
        System.out.println();
    }

    /**
     * Congratulates the player, or reveals the word if the guesses ran out
     *
     * @param game the finished game
     */
    private static void printEnding(Game game)
    {
        if (game.isWon())
        {
            System.out.println("Got it in " + game.getGuessCount() + ".");
        }
        else
        {
            System.out.println("The word was " + game.getAnswer() + ".");
        }
    }
}
