package chapter7.wordle;

/**
 * Scores one guess against one answer
 * This class stores nothing, so each call starts new
 *
 * @author Ansh
 */
public class Scorer
{
    private static final int WORD_LENGTH = 5;

    /**
     * Scores a guess against the answer
     * Greens are marked first, and each answer letter can only be used once
     *
     * @param answer the secret five-letter word
     * @param guess the five-letter word being scored
     * @return five clues, in the same order as the guess: G, Y, or a dot
     */
    public char[] score(String answer, String guess)
    {
        char[] clues = new char[WORD_LENGTH];
        boolean[] letterUsed = new boolean[WORD_LENGTH];

        markGreens(answer, guess, clues, letterUsed);
        markYellows(answer, guess, clues, letterUsed);
        return clues;
    }

    /**
     * Reports whether every clue is a green
     *
     * @param clues the five clues from a guess
     * @return true when every clue is G
     */
    public boolean isAllCorrect(char[] clues)
    {
        for (int i = 0; i < clues.length; i++)
        {
            if (clues[i] != 'G')
            {
                return false;
            }
        }
        return true;
    }

    /**
     * First pass, A letter that matches the answer in the same spot is green,
     * and that answer letter is marked used so it cannot also make a yellow
     *
     * @param answer the secret word
     * @param guess the guessed word
     * @param clues the clue array being filled in
     * @param letterUsed which answer letters have already been claimed
     */
    private void markGreens(String answer, String guess, char[] clues, boolean[] letterUsed)
    {
        for (int i = 0; i < WORD_LENGTH; i++)
        {
            if (guess.charAt(i) == answer.charAt(i))
            {
                clues[i] = 'G';
                letterUsed[i] = true;
            }
            else
            {
                clues[i] = '.';
            }
        }
    }

    /**
     * Second pass, Leftover letters that appear somewhere else in the answer are yellow,
     * Anything still unmatched stays a dot
     *
     * @param answer the secret word
     * @param guess the guessed word
     * @param clues the clue array being filled in
     * @param letterUsed which answer letters have already been claimed
     */
    private void markYellows(String answer, String guess, char[] clues, boolean[] letterUsed)
    {
        for (int i = 0; i < WORD_LENGTH; i++)
        {
            if (clues[i] == 'G')
            {
                continue;
            }

            int match = findUnusedLetter(answer, guess.charAt(i), letterUsed);
            if (match != -1)
            {
                clues[i] = 'Y';
                letterUsed[match] = true;
            }
        }
    }

    /**
     * Looks for an unused copy of a letter in the answer
     *
     * @param answer the secret word
     * @param letter the letter we still need to place
     * @param letterUsed which answer letters have already been claimed
     * @return the index of an unused match, or -1 if none is left
     */
    private int findUnusedLetter(String answer, char letter, boolean[] letterUsed)
    {
        for (int j = 0; j < WORD_LENGTH; j++)
        {
            if (!letterUsed[j] && answer.charAt(j) == letter)
            {
                return j;
            }
        }
        return -1;
    }
}
