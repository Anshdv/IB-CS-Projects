/**
   Records days one at a time and keeps only the running results

   @author Ansh
*/
public class StepLog
{
   private int goal;
   private int count;
   private int total;
   private double average;
   private int best;
   private int currentStreak;
   private int longestStreak;
   private int biggestJump;
   private int previous;

   /**
      Starts an empty log for one daily goal

      @param goal the daily step target
   */
   public StepLog(int goal)
   {
      this.goal = goal;
   }

   /**
      Records one day and updates the running results

      @param steps the step count for this day
   */
   public void add(int steps)
   {
      if (steps > best)
      {
         best = steps;
      }

      if (steps >= goal)
      {
         currentStreak++;
      }
      else
      {
         currentStreak = 0;
      }

      if (currentStreak > longestStreak)
      {
         longestStreak = currentStreak;
      }

      if (count > 0)
      {
         int increase = steps - previous;
         if (increase > biggestJump)
         {
            biggestJump = increase;
         }
      }

      total = total + steps;
      count++;
      previous = steps;
      average = (double) total / count;
   }

   /**
      Returns the daily step goal

      @return the goal
   */
   public int getGoal()
   {
      return goal;
   }

   /**
      Returns how many days have been added

      @return the day count
   */
   public int getCount()
   {
      return count;
   }

   /**
      Returns the sum of every day added

      @return the total steps
   */
   public int getTotal()
   {
      return total;
   }

   /**
      Returns the mean steps per day, or 0 when no days were added

      @return the average
   */
   public double getAverage()
   {
      return average;
   }

   /**
      Returns the highest single day, or 0 when no days were added

      @return the best day
   */
   public int getBest()
   {
      return best;
   }

   /**
      Returns the longest run of days at or above the goal

      @return the longest streak
   */
   public int getLongestStreak()
   {
      return longestStreak;
   }

   /**
      Returns the largest increase from one day to the next
      Returns 0 for one day, and when the steps never increase

      @return the biggest jump
   */
   public int getBiggestJump()
   {
      return biggestJump;
   }
}
