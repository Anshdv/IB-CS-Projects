public class Railroad extends Deed
{
   public Railroad(String name)
   {
      super(name, 200, "RAIL");
   }

   public int rent(Turn turn)
   {
      Player owner = getOwner();
      if (owner == null)
      {
         return 0;
      }
      int owned = turn.getBoard().countInGroupOwnedBy(owner, getGroup());
      if (owned == 1)
      {
         return 25;
      }
      if (owned == 2)
      {
         return 50;
      }
      if (owned == 3)
      {
         return 100;
      }
      return 200;
   }
}
