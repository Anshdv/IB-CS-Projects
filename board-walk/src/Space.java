public class Space
{
   private String name;

   public Space(String name)
   {
      this.name = name;
   }

   public String getName()
   {
      return name;
   }

   public String getGroup()
   {
      return "";
   }

   public Player getOwner()
   {
      return null;
   }

   public String landedOn(Player player, Turn turn)
   {
      return "";
   }

   public String toString()
   {
      return getClass().getSimpleName() + "[" + name + "]";
   }
}
