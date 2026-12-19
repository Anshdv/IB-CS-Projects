public class GoToJail extends Space
{
   public GoToJail(String name)
   {
      super(name);
   }

   public String landedOn(Player player, Turn turn)
   {
      player.moveTo(8);
      return player.getName() + " goes to Jail";
   }
}
