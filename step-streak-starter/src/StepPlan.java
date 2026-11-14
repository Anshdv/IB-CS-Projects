/**
   Counts how many days a rising walk takes to reach a total

   @author Ansh
*/
public class StepPlan
{
   /**
      Counts days until the running total reaches the target
      A target of 0 or less is already met and returns 0

      @param firstDay steps walked on day one
      @param dailyIncrease steps added to each later day
      @param target the running total to reach
      @return the number of days, or 0 when the target is already met
   */
   public int daysOnRamp(int firstDay, int dailyIncrease, int target)
   {
      int total = 0;
      int today = firstDay;
      int days = 0;
      while (total < target)
      {
         total = total + today;
         days++;
         today = today + dailyIncrease;
      }
      return days;
   }
}
