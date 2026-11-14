import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
   Tests for the StepLog class.

   @author Ansh
*/
public class StepLogTest
{
   @Test
   public void newLogHasNoDays()
   {
      StepLog log = new StepLog(10000);
      assertEquals(10000, log.getGoal());
      assertEquals(0, log.getCount());
      assertEquals(0, log.getTotal());
      assertEquals(0.0, log.getAverage(), 0.05);
      assertEquals(0, log.getBest());
      assertEquals(0, log.getLongestStreak());
      assertEquals(0, log.getBiggestJump());
   }

   @Test
   public void oneDayLogHasNoJump()
   {
      StepLog log = new StepLog(10000);
      log.add(7200);
      assertEquals(1, log.getCount());
      assertEquals(7200, log.getTotal());
      assertEquals(7200.0, log.getAverage(), 0.05);
      assertEquals(7200, log.getBest());
      assertEquals(0, log.getLongestStreak());
      assertEquals(0, log.getBiggestJump());
   }

   @Test
   public void totalAndAverageOverSeveralDays()
   {
      StepLog log = sampleLog();
      assertEquals(9, log.getCount());
      assertEquals(86450, log.getTotal());
      assertEquals(9605.6, log.getAverage(), 0.05);
   }

   @Test
   public void averageIsZeroWhenNoDaysAdded()
   {
      StepLog log = new StepLog(8000);
      assertEquals(0.0, log.getAverage(), 0.05);
   }

   @Test
   public void bestDayCanBeTheFirstDay()
   {
      StepLog log = new StepLog(5000);
      log.add(14000);
      log.add(9000);
      log.add(8000);
      assertEquals(14000, log.getBest());
   }

   @Test
   public void streakStillRunningOnLastDay()
   {
      StepLog log = new StepLog(10000);
      log.add(10000);
      log.add(11000);
      log.add(12000);
      assertEquals(3, log.getLongestStreak());
   }

   @Test
   public void longerStreakAfterAShorterOne()
   {
      StepLog log = sampleLog();
      assertEquals(3, log.getLongestStreak());
      assertEquals(15000, log.getBest());
      assertEquals(7050, log.getBiggestJump());
   }

   @Test
   public void dayEqualToGoalContinuesAndOneBelowEnds()
   {
      StepLog log = new StepLog(10000);
      log.add(10000);
      log.add(9999);
      assertEquals(1, log.getLongestStreak());
      log.add(10000);
      log.add(10000);
      assertEquals(4, log.getCount());
      assertEquals(2, log.getLongestStreak());
   }

   @Test
   public void biggestJumpWhenStepsOnlyDecrease()
   {
      StepLog log = new StepLog(1000);
      log.add(9000);
      log.add(4000);
      log.add(1000);
      assertEquals(0, log.getBiggestJump());
      assertEquals(9000, log.getBest());
      assertEquals(14000, log.getTotal());
   }

   @Test
   public void equalRiseDoesNotReplaceBiggestJump()
   {
      StepLog log = new StepLog(100);
      log.add(100);
      log.add(300);
      log.add(500);
      assertEquals(200, log.getBiggestJump());
   }

   private StepLog sampleLog()
   {
      StepLog log = new StepLog(10000);
      log.add(7200);
      log.add(10400);
      log.add(11000);
      log.add(9800);
      log.add(3000);
      log.add(10050);
      log.add(12000);
      log.add(15000);
      log.add(8000);
      return log;
   }
}
