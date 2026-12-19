import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
   Tests for the Player class.

   These tests are part of the specification. Your Player class must pass every
   one of them without any of them being changed.
*/
public class PlayerTest
{
   @Test
   public void newPlayerStartsOnGoWithTheGivenBalance()
   {
      Player p = new Player("Ada", 500);
      assertEquals("Ada", p.getName());
      assertEquals(500, p.getBalance());
      assertEquals(0, p.getPosition());
   }

   @Test
   public void collectAddsToTheBalance()
   {
      Player p = new Player("Ada", 500);
      p.collect(200);
      assertEquals(700, p.getBalance());
   }

   @Test
   public void payTakesFromTheBalance()
   {
      Player p = new Player("Ada", 500);
      p.pay(140);
      assertEquals(360, p.getBalance());
   }

   @Test
   public void aPlayerMayGoBelowZero()
   {
      Player p = new Player("Bo", 50);
      p.pay(200);
      assertEquals(-150, p.getBalance());
   }

   @Test
   public void advanceMovesForwardWithoutPassingGo()
   {
      Player p = new Player("Ada", 500);
      boolean passedGo = p.advance(7, 20);
      assertEquals(7, p.getPosition());
      assertFalse(passedGo, "a player who has not reached the end has not passed Go");
   }

   @Test
   public void advanceWrapsAroundAndReportsPassingGo()
   {
      Player p = new Player("Ada", 500);
      p.advance(18, 20);
      boolean passedGo = p.advance(5, 20);
      assertEquals(3, p.getPosition(), "18 plus 5 on a 20 space board is space 3");
      assertTrue(passedGo, "going past the end of the board passes Go");
   }

   @Test
   public void landingExactlyOnGoCountsAsPassingIt()
   {
      Player p = new Player("Ada", 500);
      p.advance(18, 20);
      boolean passedGo = p.advance(2, 20);
      assertEquals(0, p.getPosition());
      assertTrue(passedGo, "landing on Go counts as passing it");
   }

   @Test
   public void moveToJumpsWithoutReportingAnything()
   {
      Player p = new Player("Ada", 500);
      p.advance(16, 20);
      p.moveTo(8);
      assertEquals(8, p.getPosition());
      assertEquals(500, p.getBalance(), "being moved does not change the balance");
   }

   @Test
   public void moveToBackwardsDoesNotPayAnything()
   {
      Player p = new Player("Bo", 300);
      p.advance(12, 20);
      p.moveTo(0);
      assertEquals(0, p.getPosition());
      assertEquals(300, p.getBalance(), "moveTo never pays, even when it lands on Go");
   }

   @Test
   public void toStringNamesThePlayerTheBalanceAndThePosition()
   {
      Player p = new Player("Ada", 500);
      p.advance(4, 20);
      assertEquals("Ada $500 at 4", p.toString());
   }
}
