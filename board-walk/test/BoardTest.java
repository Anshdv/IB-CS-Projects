import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BoardTest
{
   @Test
   public void boardHasTwentySpaces()
   {
      Board board = new Board();
      assertEquals(20, board.size());
   }

   @Test
   public void countingGroupForPlayerOwningNothingGivesZero()
   {
      Board board = new Board();
      Player ada = new Player("Ada", 500);
      assertEquals(0, board.countInGroupOwnedBy(ada, "BROWN"));
      assertEquals(0, board.countInGroupOwnedBy(ada, "RAIL"));
   }

   @Test
   public void countingGroupForNullGivesZero()
   {
      Board board = new Board();
      assertEquals(0, board.countInGroupOwnedBy(null, "BROWN"));
      assertEquals(0, board.countInGroupOwnedBy(null, "RAIL"));
      assertEquals(0, board.countInGroupOwnedBy(null, "UTIL"));
      assertFalse(board.ownsWholeGroup(null, "BROWN"));
   }

   @Test
   public void ownsWholeGroupFalseUntilEverySpaceInGroupIsOwned()
   {
      Board board = new Board();
      Player ada = new Player("Ada", 500);
      Turn turn = new Turn(4, board);

      assertFalse(board.ownsWholeGroup(ada, "BROWN"));

      board.getSpace(1).landedOn(ada, turn);
      assertEquals(1, board.countInGroupOwnedBy(ada, "BROWN"));
      assertFalse(board.ownsWholeGroup(ada, "BROWN"));

      board.getSpace(3).landedOn(ada, turn);
      assertEquals(2, board.countInGroupOwnedBy(ada, "BROWN"));
      assertTrue(board.ownsWholeGroup(ada, "BROWN"));
   }

   @Test
   public void spacesNobodyCanOwnAreNeverCountedInGroup()
   {
      Board board = new Board();
      Player ada = new Player("Ada", 500);

      assertEquals("", board.getSpace(0).getGroup());
      assertEquals("", board.getSpace(2).getGroup());
      assertEquals("", board.getSpace(8).getGroup());
      assertEquals("", board.getSpace(12).getGroup());
      assertEquals("", board.getSpace(16).getGroup());

      assertEquals(0, board.countInGroupOwnedBy(ada, ""));
      assertEquals(0, board.countInGroupOwnedBy(ada, "BROWN"));
      assertFalse(board.ownsWholeGroup(ada, ""));
   }
}
