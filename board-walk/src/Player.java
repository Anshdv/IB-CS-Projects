public class Player
{
   private String name;
   private int balance;
   private int position;

   public Player(String name, int startingBalance)
   {
      this.name = name;
      this.balance = startingBalance;
      this.position = 0;
   }

   public String getName()
   {
      return name;
   }

   public int getBalance()
   {
      return balance;
   }

   public int getPosition()
   {
      return position;
   }

   public void collect(int amount)
   {
      balance = balance + amount;
   }

   public void pay(int amount)
   {
      balance = balance - amount;
   }

   public boolean advance(int steps, int boardSize)
   {
      position = position + steps;
      if (position >= boardSize)
      {
         position = position % boardSize;
         return true;
      }
      return false;
   }

   public void moveTo(int spaceNumber)
   {
      position = spaceNumber;
   }

   public String toString()
   {
      return name + " $" + balance + " at " + position;
   }
}
