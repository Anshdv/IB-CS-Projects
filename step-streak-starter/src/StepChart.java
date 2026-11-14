/**
   Turns step counts into text bars and day numbers into a calendar

   @author Ansh
*/
public class StepChart
{
   /**
      Returns one # for each whole block. Leftover steps are dropped

      @param steps the number of steps walked
      @param stepsPerBlock how many steps one # stands for
      @return the bar, or "" when no whole block fits
   */
   public String bar(int steps, int stepsPerBlock)
   {
      int blocks = steps / stepsPerBlock;
      String marks = "";
      for (int i = 0; i < blocks; i++)
      {
         marks = marks + "#";
      }
      return marks;
   }

   /**
      Lists days 1 through days, four columns wide, with a newline each row

      @param days how many days to list
      @param daysPerRow how many day numbers go on one row
      @return the calendar text, or "" when days is 0
   */
   public String calendar(int days, int daysPerRow)
   {
      String table = "";
      for (int day = 1; day <= days; day++)
      {
         table = table + String.format("%4d", day);
         if (day % daysPerRow == 0)
         {
            table = table + "\n";
         }
         else if (day == days)
         {
            table = table + "\n";
         }
      }
      return table;
   }
}
