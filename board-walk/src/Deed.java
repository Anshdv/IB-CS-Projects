public class Deed extends Space
{
   private int price;
   private String group;
   private Player owner;

   public Deed(String name, int price, String group)
   {
      super(name);
      this.price = price;
      this.group = group;
      this.owner = null;
   }

   public int getPrice()
   {
      return price;
   }

   public String getGroup()
   {
      return group;
   }

   public Player getOwner()
   {
      return owner;
   }

   public void setOwner(Player player)
   {
      owner = player;
   }

   public int rent(Turn turn)
   {
      return 0;
   }

   public String landedOn(Player player, Turn turn)
   {
      if (owner == null)
      {
         if (player.getBalance() >= price)
         {
            player.pay(price);
            owner = player;
            return player.getName() + " buys " + getName() + " for $" + price;
         }
         return player.getName() + " cannot afford " + getName();
      }

      if (owner == player)
      {
         return player.getName() + " already owns " + getName();
      }

      int amount = rent(turn);
      player.pay(amount);
      owner.collect(amount);
      return player.getName() + " pays $" + amount + " rent to " + owner.getName();
   }

   public boolean equals(Object other)
   {
      if (other == null)
      {
         return false;
      }
      if (getClass() != other.getClass())
      {
         return false;
      }
      Deed otherDeed = (Deed) other;
      return getName().equals(otherDeed.getName())
            && price == otherDeed.price
            && group.equals(otherDeed.group);
   }

   public String toString()
   {
      String ownerText = "unowned";
      if (owner != null)
      {
         ownerText = owner.getName();
      }
      return getClass().getSimpleName() + "[" + getName() + ", " + group
            + ", $" + price + ", " + ownerText + "]";
   }
}
