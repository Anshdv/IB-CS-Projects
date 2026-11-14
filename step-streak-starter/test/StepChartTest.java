import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
   Tests for the StepChart class.

   These tests are part of the specification. Your StepChart must pass every
   one of them, unchanged. Read them before you write any code: they tell you
   exactly what bar and calendar must return, down to the spaces.

   @author Your Name Here
*/
public class StepChartTest
{
   @Test
   public void barDrawsOneBlockPerWholeUnit()
   {
      StepChart chart = new StepChart();
      assertEquals("###", chart.bar(7200, 2000));
   }

   @Test
   public void barRoundsDownAndNeverUp()
   {
      StepChart chart = new StepChart();
      assertEquals("", chart.bar(1999, 2000));
      assertEquals("#", chart.bar(2000, 2000));
   }

   @Test
   public void barOfZeroStepsIsEmpty()
   {
      StepChart chart = new StepChart();
      assertEquals("", chart.bar(0, 2000));
   }

   @Test
   public void barHandlesALongRow()
   {
      StepChart chart = new StepChart();
      assertEquals("#######", chart.bar(15000, 2000));
   }

   @Test
   public void calendarFillsOneCompleteRow()
   {
      StepChart chart = new StepChart();
      assertEquals("   1   2   3   4   5   6   7\n", chart.calendar(7, 7));
   }

   @Test
   public void calendarStartsANewRowWhenTheFirstIsFull()
   {
      StepChart chart = new StepChart();
      assertEquals("   1   2   3   4   5   6   7\n   8   9\n", chart.calendar(9, 7));
   }

   @Test
   public void calendarPadsEveryDayToFourColumns()
   {
      StepChart chart = new StepChart();
      assertEquals("   1   2   3\n   4   5\n", chart.calendar(5, 3));
   }

   @Test
   public void calendarOfOneDayIsOneShortRow()
   {
      StepChart chart = new StepChart();
      assertEquals("   1\n", chart.calendar(1, 7));
   }

   @Test
   public void calendarOfNoDaysIsEmpty()
   {
      StepChart chart = new StepChart();
      assertEquals("", chart.calendar(0, 7));
   }
}
