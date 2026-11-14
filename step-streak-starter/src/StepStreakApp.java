import java.util.Scanner;

/**
   Reads days until -1 and prints the bars and the summary

   @author Ansh
*/
public class StepStreakApp
{
   /**
      Runs the step-streak program

      @param args command-line arguments, unused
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
            System.out.printf("%8d  %s\n", steps, chart.bar(steps, 2000));
            day = day + 1;
            System.out.print("Day " + day + ": ");
            steps = in.nextInt();
         }

         System.out.println();
         System.out.println("Days recorded:  " + log.getCount());
         System.out.println("Total steps:    " + log.getTotal());
         System.out.printf("Average:        %.1f\n", log.getAverage());
         System.out.println("Best day:       " + log.getBest());
         System.out.println("Longest streak: " + log.getLongestStreak()
               + " days at or above " + log.getGoal());
         System.out.println("Biggest jump:   " + log.getBiggestJump());
         System.out.println();
         System.out.print(chart.calendar(log.getCount(), 7));
      }
   }
}
