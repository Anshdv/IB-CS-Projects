package chapter7.wordle;

/**
 * Tests for the Game class. Write them yourself.
 *
 * Use the constructor that takes the answer. A game that picks its own word
 * at random cannot be tested, which is the whole reason that second
 * constructor exists.
 *
 * Cover at least:
 *   - a new game has no guesses and is not over
 *   - the constructor that takes a word uses that word as the answer
 *   - the constructor that takes no word picks a five-letter word
 *   - guessing stores the guess, and getGuess returns it
 *   - guessing returns the same clues the Scorer would
 *   - a correct guess wins, and the game is over
 *   - six wrong guesses end the game without winning
 *   - guessesLeft counts down and reaches zero
 *   - a game that has been won does not keep accepting guesses, OR document
 *     what your version does if it is asked to
 */
public class GameTest
{
}
