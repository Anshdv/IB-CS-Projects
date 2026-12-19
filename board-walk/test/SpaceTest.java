import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class SpaceTest
{
   @Test
   public void plainSpaceReportsGivenName()
   {
      Space jail = new Space("Jail");
      assertEquals("Jail", jail.getName());
   }

   @Test
   public void plainSpaceHasNoGroupOrOwner()
   {
      Space go = new Space("Go");
      assertEquals("", go.getGroup());
      assertNull(go.getOwner());
   }

   @Test
   public void landingOnPlainSpaceDoesNothing()
   {
      Space parking = new Space("Free Parking");
      Player ada = new Player("Ada", 500);
      Board board = new Board();
      Turn turn = new Turn(4, board);

      String result = parking.landedOn(ada, turn);

      assertEquals("", result);
      assertEquals("Ada", ada.getName());
      assertEquals(500, ada.getBalance());
      assertEquals(0, ada.getPosition());
   }

   @Test
   public void toStringNamesClassThatObjectIs()
   {
      Space jail = new Space("Jail");
      Property baltic = new Property("Baltic Ave", 60, "BROWN", 4);

      assertEquals("Space[Jail]", jail.toString());
      assertEquals("Property[Baltic Ave, BROWN, $60, unowned]", baltic.toString());
   }
}
