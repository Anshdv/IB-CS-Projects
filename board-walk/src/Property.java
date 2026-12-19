public class Property extends Deed
{
   private int baseRent;

   public Property(String name, int price, String group, int baseRent)
   {
      super(name, price, group);
      this.baseRent = baseRent;
   }

   public int rent(Turn turn)
   {
      Player owner = getOwner();
      if (owner != null && turn.getBoard().ownsWholeGroup(owner, getGroup()))
      {
         return baseRent * 2;
      }
      return baseRent;
   }
}
