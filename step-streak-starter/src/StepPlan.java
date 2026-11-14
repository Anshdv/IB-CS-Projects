/**
   Answers how long a ramp of daily steps takes to reach a total.
   This class knows nothing about a step log, and it never reads
   input or prints.

   @author Ansh
*/
public class StepPlan
{
   /**
      Counts the days until a rising daily walk reaches a total.
      Day one is firstDay steps. Each later day adds dailyIncrease
      to the previous day, and those days are added into a running total.
      The count stops on the day the total reaches or passes the target.

      A target of zero or less is already met, so the method returns 0
      and no day is walked. When dailyIncrease is 0, every day is
      firstDay steps.

      @param firstDay steps walked on day one
      @param dailyIncrease steps added to the daily amount after each day
      @param target the running total that must be reached
      @return how many days the ramp takes, or 0 when the target is already met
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
