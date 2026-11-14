STEP STREAK
Chapter 6 Programming Assignment  ·  Loops


OPENING THE PROJECT
  Open IntelliJ. File > Open, choose this folder.
  Right-click the src folder   > Mark Directory as > Sources Root.
  Right-click the test folder  > Mark Directory as > Test Sources Root.
  If the test file is underlined in red, hover over the word Test and
  let IntelliJ add JUnit 5 to the project.

WHAT IS IN HERE
  src/StepLog.java            empty. you write it.
  src/StepChart.java          empty. you write it.
  src/StepPlan.java           empty. you write it.
  src/StepStreakApp.java      a main method and nothing else. you write it.
  test/StepChartTest.java     WRITTEN FOR YOU. nine tests. do not change them.
  test/StepLogTest.java       empty, with a list of what you must cover.
  test/StepPlanTest.java      empty, with a list of what you must cover.
  docs/SAMPLE-RUN.txt         exactly what your program should print.
  docs/FLOWCHART.txt          what to draw and what the symbols mean.

THIS PROJECT DOES NOT COMPILE YET. THAT IS ON PURPOSE.
  StepChartTest calls bar and calendar. Neither method exists.
  Those errors are your to-do list. Making StepChartTest compile means
  writing exactly the methods it asks for, with exactly the right
  parameters and return type. That is the fastest way to learn what a
  contract is.

  Receiving a project that does not compile is the assignment.
  Handing one back is not. See SUBMITTING.

WHERE TO START
  Read docs/SAMPLE-RUN.txt.
  Read test/StepChartTest.java. It tells you what bar and calendar return.
  Write StepChart first and get those nine tests green. Then StepPlan.
  Then StepLog, which is the real work. Then the app last.

WHAT YOU HAVE LEARNED THAT YOU NEED
  while, for, if / else, Scanner, String.format or printf,
  integer division, and += on a running total.

WHAT YOU HAVE NOT LEARNED AND DO NOT NEED
  Arrays. Lists. File reading. Nothing in this project stores the sequence
  of days. Each day is seen once, as it arrives, and then it is gone.
  That is the whole point: everything you report has to be worked out in
  one pass.

THE RULE THAT CANNOT BE BROKEN
  StepLog, StepChart and StepPlan never read and never print.
  No Scanner, no System.out, not one println, not even while debugging.
  All input and all output happens in StepStreakApp.

  A business class containing println scores zero for that class, with no
  partial credit. The reason is not style: a class that does not print can
  be tested automatically, which is what makes the unit test requirement
  possible at all.

SUBMITTING
  Run git init on the first day and commit at least four times as you work.
  Export your flowchart into the src folder.
  Close IntelliJ. Zip this whole folder, including the hidden .git folder.
  Upload the zip to Canvas before the lockout date.
  Confirm your code COMPILES before you zip it. If a method defeats you,
  leave it returning a placeholder with a TODO comment so the rest of
  your work can still be run and graded.
