package chapter7.wordle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the Game class
 * Every game here is started with a chosen word, except the one check
 * that the random constructor picks a five-letter word
 *
 * @author Ansh
 */
public class GameTest
{
    @Test
    public void aNewGameHasNoGuessesAndIsNotOver()
    {
        Game game = new Game("SPEED");

        assertEquals(0, game.getGuessCount());
        assertEquals(6, game.guessesLeft());
        assertFalse(game.isWon());
        assertFalse(game.isOver());
    }

    @Test
    public void theWordConstructorUsesThatWord()
    {
        Game game = new Game("SPEED");

        assertEquals("SPEED", game.getAnswer());
    }

    @Test
    public void theRandomConstructorPicksAFiveLetterWord()
    {
        Game game = new Game();

        assertEquals(5, game.getAnswer().length());
        assertEquals(0, game.getGuessCount());
        assertFalse(game.isWon());
        assertFalse(game.isOver());
    }

    @Test
    public void guessingStoresTheWordAndReturnsIt()
    {
        Game game = new Game("SPEED");

        game.guess("CRANE");
        game.guess("SHEET");

        assertEquals(2, game.getGuessCount());
        assertEquals("CRANE", game.getGuess(0));
        assertEquals("SHEET", game.getGuess(1));
    }

    @Test
    public void guessingReturnsTheSameCluesAsTheScorer()
    {
        Game game = new Game("SPEED");
        Scorer scorer = new Scorer();

        char[] clues = game.guess("CRANE");

        assertArrayEquals(scorer.score("SPEED", "CRANE"), clues);
    }

    @Test
    public void aCorrectGuessWinsAndTheGameIsOver()
    {
        Game game = new Game("SPEED");

        char[] clues = game.guess("SPEED");

        assertArrayEquals("GGGGG".toCharArray(), clues);
        assertTrue(game.isWon());
        assertTrue(game.isOver());
        assertEquals(1, game.getGuessCount());
        assertEquals(5, game.guessesLeft());
    }

    @Test
    public void guessesLeftCountsDown()
    {
        Game game = new Game("SPEED");

        assertEquals(6, game.guessesLeft());
        game.guess("CRANE");
        assertEquals(5, game.guessesLeft());
        game.guess("SHEET");
        assertEquals(4, game.guessesLeft());
        assertFalse(game.isOver());
    }

    @Test
    public void sixWrongGuessesEndTheGameWithoutWinning()
    {
        Game game = new Game("SPEED");
        String[] wrong = {"CRANE", "BLOOM", "FIGHT", "AUDIO", "PLANT", "SHEET"};

        for (int i = 0; i < wrong.length; i++)
        {
            game.guess(wrong[i]);
            assertFalse(game.isWon());
        }

        assertTrue(game.isOver());
        assertEquals(6, game.getGuessCount());
        assertEquals(0, game.guessesLeft());
        assertEquals("CRANE", game.getGuess(0));
        assertEquals("SHEET", game.getGuess(5));
    }

    @Test
    public void aWinOnTheSixthGuessStillCountsAsAWin()
    {
        Game game = new Game("SPEED");

        game.guess("CRANE");
        game.guess("BLOOM");
        game.guess("FIGHT");
        game.guess("AUDIO");
        game.guess("PLANT");
        game.guess("SPEED");

        assertTrue(game.isWon());
        assertTrue(game.isOver());
        assertEquals(0, game.guessesLeft());
        assertEquals("SPEED", game.getGuess(5));
    }

    @Test
    public void aWonGameDoesNotKeepAcceptingGuesses()
    {
        Game game = new Game("SPEED");
        game.guess("SPEED");

        char[] ignored = game.guess("CRANE");

        assertArrayEquals(".....".toCharArray(), ignored);
        assertEquals(1, game.getGuessCount());
        assertTrue(game.isWon());
        assertTrue(game.isOver());
    }

    @Test
    public void aLostGameDoesNotKeepAcceptingGuesses()
    {
        Game game = new Game("SPEED");
        game.guess("CRANE");
        game.guess("BLOOM");
        game.guess("FIGHT");
        game.guess("AUDIO");
        game.guess("PLANT");
        game.guess("SHEET");

        char[] ignored = game.guess("SPEED");

        assertArrayEquals(".....".toCharArray(), ignored);
        assertEquals(6, game.getGuessCount());
        assertFalse(game.isWon());
        assertTrue(game.isOver());
    }
}
