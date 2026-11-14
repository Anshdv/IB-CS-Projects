import java.util.Scanner;

/**
   Reads a daily step goal and a sequence of days ending at -1,
   then prints each day's bar and the summary of the log.
   All input and output for this project lives here.

   @author Ansh
*/
public class StepStreakApp
{
   /**
      Runs the step-streak program.

      @param args unused command-line arguments
   */
   public static void main(String[] args)
   {
      Scanner in = new Scanner(System.in);
      StepChart chart = new StepChart();

      System.out.print("Daily step goal: ");
      int goal = in.nextInt();
      System.out.println("Enter each day's steps. Type -1 when you are done.");

      System.out.print("Day 1: ");
      int steps = in.nextInt();
      if (steps == -1)
      {
         System.out.println("No days were entered.");
      }
      else
      {
         StepLog log = new StepLog(goal);
         int day = 1;
         while (steps != -1)
         {
            log.add(steps);
            System.out.printf("%8d  %s%n", steps, chart.bar(steps, 2000));
            day++;
            System.out.print("Day " + day + ": ");
            steps = in.nextInt();
         }

         System.out.println();
         System.out.printf("%-16s%d%n", "Days recorded:", log.getCount());
         System.out.printf("%-16s%d%n", "Total steps:", log.getTotal());
         System.out.printf("%-16s%.1f%n", "Average:", log.getAverage());
         System.out.printf("%-16s%d%n", "Best day:", log.getBest());
         System.out.printf("%-16s%d days at or above %d%n",
               "Longest streak:", log.getLongestStreak(), log.getGoal());
         System.out.printf("%-16s%d%n", "Biggest jump:", log.getBiggestJump());
         System.out.println();
         System.out.print(chart.calendar(log.getCount(), 7));
      }
   }
}
