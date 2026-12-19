public class Turn
{
   private int roll;
   private Board board;

   public Turn(int roll, Board board)
   {
      this.roll = roll;
      this.board = board;
   }

   public int getRoll()
   {
      return roll;
   }

   public Board getBoard()
   {
      return board;
   }
}
