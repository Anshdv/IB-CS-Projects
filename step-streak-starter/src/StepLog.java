/**
   Records a step log one day at a time and keeps only the running
   results. Days are not stored. This class never reads input or prints.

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
      Starts an empty log for one daily goal.

      @param goal the daily step target; a day at or above this continues a streak
   */
   public StepLog(int goal)
   {
      this.goal = goal;
   }

   /**
      Records one day, in the order the days happened.
      Three decisions, in this order: whether the day is a new best,
      whether it continues the streak, and whether the rise from the
      previous day is a new biggest jump.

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
      longestStreak = Math.max(longestStreak, currentStreak);

      if (count > 0 && steps - previous > biggestJump)
      {
         biggestJump = steps - previous;
      }

      total = total + steps;
      count++;
      previous = steps;
      average = (double) total / count;
   }

   /**
      Returns the goal this log was constructed with.

      @return the daily step goal
   */
   public int getGoal()
   {
      return goal;
   }

   /**
      Returns how many days have been added.

      @return the number of days, not counting a sentinel
   */
   public int getCount()
   {
      return count;
   }

   /**
      Returns the sum of every day added.

      @return the running total of steps
   */
   public int getTotal()
   {
      return total;
   }

   /**
      Returns the mean steps per day.
      The result is 0 when no days have been added.

      @return the average steps per day
   */
   public double getAverage()
   {
      return average;
   }

   /**
      Returns the highest single day.
      The result is 0 when no days have been added.

      @return the best day so far
   */
   public int getBest()
   {
      return best;
   }

   /**
      Returns the length of the longest run of consecutive days
      at or above the goal.

      @return the longest streak
   */
   public int getLongestStreak()
   {
      return longestStreak;
   }

   /**
      Returns the largest increase from one day to the next.
      A drop is not a jump. The result is 0 when fewer than two days
      have been added, including a log of exactly one day, and it is
      0 when the steps never increase.

      @return the biggest single-day jump
   */
   public int getBiggestJump()
   {
      return biggestJump;
   }
}
