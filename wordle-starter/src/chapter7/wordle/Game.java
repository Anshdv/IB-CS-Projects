package chapter7.wordle;

import java.util.ArrayList;

/**
 * One game in progress: the answer, the guesses made so far, and whether it is finished
 *
 * @author Ansh
 */
public class Game
{
    private static final int MAX_GUESSES = 6;
    private static final int WORD_LENGTH = 5;

    private String answer;
    private ArrayList<String> guesses;
    private boolean won;
    private Scorer scorer;

    /**
     * Starts a game on a word chosen at random from the word bank
     * The game begins with no guesses, nothing won, and six guesses left
     */
    public Game()
    {
        this(new WordBank().pick());
    }

    /**
     * Starts a game on exactly the given word
     * The game begins with no guesses, nothing won, and six guesses left
     *
     * @param word the secret word for this game
     */
    public Game(String word)
    {
        answer = word;
        guesses = new ArrayList<String>();
        won = false;
        scorer = new Scorer();
    }

    /**
     * Returns the secret word
     *
     * @return the answer this game is using
     */
    public String getAnswer()
    {
        return answer;
    }

    /**
     * Scores the word, remembers it as a guess, and returns the clues
     * A guess that is all green wins the game
     * Once the game is over, later guesses are ignored and do not count
     *
     * @param word the five-letter guess
     * @return the clues for this guess, or five dots if the game is already over
     */
    public char[] guess(String word)
    {
        if (isOver())
        {
            return blankClues();
        }

        char[] clues = scorer.score(answer, word);
        guesses.add(word);

        if (scorer.isAllCorrect(clues))
        {
            won = true;
        }

        return clues;
    }

    /**
     * How many guesses have been made
     *
     * @return the number of guesses stored so far
     */
    public int getGuessCount()
    {
        return guesses.size();
    }

    /**
     * The guess made at a position, counting from 0
     *
     * @param position which guess to return
     * @return the word guessed at that position
     */
    public String getGuess(int position)
    {
        return guesses.get(position);
    }

    /**
     * How many guesses remain of the six
     *
     * @return the number of guesses still available
     */
    public int guessesLeft()
    {
        return MAX_GUESSES - guesses.size();
    }

    /**
     * True once a guess has been all green
     *
     * @return true if the player has won
     */
    public boolean isWon()
    {
        return won;
    }

    /**
     * True when the game has been won or all six guesses are used
     *
     * @return true if the game is finished
     */
    public boolean isOver()
    {
        return won || guesses.size() == MAX_GUESSES;
    }

    /**
     * Five dots, used when a guess arrives after the game is already over
     *
     * @return an array of five dots
     */
    private char[] blankClues()
    {
        char[] dots = new char[WORD_LENGTH];
        for (int i = 0; i < WORD_LENGTH; i++)
        {
            dots[i] = '.';
        }
        return dots;
    }
}
