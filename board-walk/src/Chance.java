public class Chance extends Space
{
   private int nextCard;

   public Chance(String name)
   {
      super(name);
      nextCard = 1;
   }

   public String landedOn(Player player, Turn turn)
   {
      if (nextCard == 1)
      {
         nextCard = 2;
         player.moveTo(0);
         player.collect(200);
         return player.getName() + " draws a Chance card and advances to Go, collecting $200";
      }

      nextCard = 1;
      player.pay(15);
      return player.getName() + " draws a Chance card and pays $15";
   }
}
