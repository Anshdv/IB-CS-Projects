/**
   Turns step counts into text bars and day numbers into a calendar.
   This class knows nothing about goals or streaks, and it never reads
   input or prints.

   @author Ansh
*/
public class StepChart
{
   /**
      Builds a bar of one # for each whole block in a step count.
      Extra steps that do not fill a block are dropped, never rounded up.

      @param steps the number of steps walked
      @param stepsPerBlock how many steps one # stands for
      @return the bar, or an empty string when the count fills no whole block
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
      Lists day numbers from 1 through the given count, each in a field
      four characters wide. A newline follows every full row and the last
      row, including a last row that is not full.

      @param days how many days to print, starting at 1
      @param daysPerRow how many day numbers go on one row
      @return the calendar text, or an empty string when days is 0
   */
   public String calendar(int days, int daysPerRow)
   {
      String table = "";
      for (int day = 1; day <= days; day++)
      {
         table = table + String.format("%4d", day);
         if (day % daysPerRow == 0 || day == days)
         {
            table = table + "\n";
         }
      }
      return table;
   }
}
