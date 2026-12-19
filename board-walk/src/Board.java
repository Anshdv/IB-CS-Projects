public class Board
{
   public static final int PASS_GO_AMOUNT = 200;

   private Space[] spaces;

   public Board()
   {
      spaces = new Space[20];
      spaces[0] = new Space("Go");
      spaces[1] = new Property("Mediterranean Ave", 60, "BROWN", 2);
      spaces[2] = new Chance("Chance");
      spaces[3] = new Property("Baltic Ave", 60, "BROWN", 4);
      spaces[4] = new Railroad("Reading Railroad");
      spaces[5] = new Property("Oriental Ave", 100, "LTBLUE", 6);
      spaces[6] = new Utility("Electric Company");
      spaces[7] = new Property("Vermont Ave", 100, "LTBLUE", 6);
      spaces[8] = new Space("Jail");
      spaces[9] = new Property("St. Charles Place", 140, "PINK", 10);
      spaces[10] = new Railroad("Pennsylvania Railroad");
      spaces[11] = new Property("States Ave", 140, "PINK", 10);
      spaces[12] = new Space("Free Parking");
      spaces[13] = new Property("Virginia Ave", 160, "PINK", 12);
      spaces[14] = new Utility("Water Works");
      spaces[15] = new Railroad("B&O Railroad");
      spaces[16] = new GoToJail("Go To Jail");
      spaces[17] = new Property("Pacific Ave", 300, "GREEN", 26);
      spaces[18] = new Chance("Chance");
      spaces[19] = new Railroad("Short Line");
   }

   public int size()
   {
      return spaces.length;
   }

   public Space getSpace(int spaceNumber)
   {
      return spaces[spaceNumber];
   }

   public int countInGroupOwnedBy(Player player, String groupName)
   {
      if (player == null)
      {
         return 0;
      }

      int count = 0;
      for (int i = 0; i < spaces.length; i++)
      {
         Space space = spaces[i];
         if (space.getGroup().equals(groupName) && space.getOwner() == player)
         {
            count++;
         }
      }
      return count;
   }

   public boolean ownsWholeGroup(Player player, String groupName)
   {
      if (player == null)
      {
         return false;
      }

      int groupSize = 0;
      int owned = 0;
      for (int i = 0; i < spaces.length; i++)
      {
         Space space = spaces[i];
         if (space.getGroup().equals(groupName))
         {
            groupSize++;
            if (space.getOwner() == player)
            {
               owned++;
            }
         }
      }
      return groupSize > 0 && owned == groupSize;
   }
}
