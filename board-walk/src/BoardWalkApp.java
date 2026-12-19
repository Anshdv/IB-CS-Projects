public class BoardWalkApp
{
   public static void main(String[] args)
   {
      Board board = new Board();
      Player ada = new Player("Ada", 500);
      Player bo = new Player("Bo", 500);
      Player[] players = { ada, bo };

      int[] rolls = {
         4, 6, 5, 5,
         3, 3, 4, 2,
         6, 5, 3, 4,
         2, 6, 5, 1
      };

      int current = 0;
      for (int i = 0; i < rolls.length; i++)
      {
         Player player = players[current];
         int roll = rolls[i];
         boolean passedGo = player.advance(roll, board.size());
         Space space = board.getSpace(player.getPosition());

         System.out.println("Turn " + (i + 1) + ": " + player.getName()
               + " rolls " + roll + " -> space " + player.getPosition()
               + "  " + space.getName());

         if (passedGo)
         {
            player.collect(Board.PASS_GO_AMOUNT);
            System.out.println("      " + player.getName() + " passed Go and collected $"
                  + Board.PASS_GO_AMOUNT);
         }

         Turn turn = new Turn(roll, board);
         String result = space.landedOn(player, turn);
         if (!result.equals(""))
         {
            System.out.println("      " + result);
         }

         current = 1 - current;
      }

      System.out.println();
      System.out.println(ada);
      System.out.println(bo);
   }
}
