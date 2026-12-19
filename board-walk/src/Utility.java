public class Utility extends Deed
{
   public Utility(String name)
   {
      super(name, 150, "UTIL");
   }

   public int rent(Turn turn)
   {
      Player owner = getOwner();
      if (owner == null)
      {
         return 0;
      }
      int owned = turn.getBoard().countInGroupOwnedBy(owner, getGroup());
      if (owned >= 2)
      {
         return 10 * turn.getRoll();
      }
      return 4 * turn.getRoll();
   }
}
