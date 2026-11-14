import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
   Tests for the StepPlan class.

   @author Ansh
*/
public class StepPlanTest
{
   @Test
   public void severalDaysToReachTheTarget()
   {
      StepPlan plan = new StepPlan();
      assertEquals(9, plan.daysOnRamp(4000, 500, 50000));
   }

   @Test
   public void targetReachedOnTheFirstDay()
   {
      StepPlan plan = new StepPlan();
      assertEquals(1, plan.daysOnRamp(4000, 500, 4000));
      assertEquals(1, plan.daysOnRamp(8000, 100, 5000));
   }

   @Test
   public void targetAlreadyMetBeforeAnyDay()
   {
      StepPlan plan = new StepPlan();
      assertEquals(0, plan.daysOnRamp(4000, 500, 0));
      assertEquals(0, plan.daysOnRamp(4000, 500, -10));
   }

   @Test
   public void incrementOfZeroRepeatsTheSameDay()
   {
      StepPlan plan = new StepPlan();
      assertEquals(5, plan.daysOnRamp(2000, 0, 10000));
   }
}
