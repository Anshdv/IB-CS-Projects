WORDLE
Big Java Chapter 7 - Arrays and Array Lists

SETUP

1. Unzip this folder somewhere you can find it again.
2. In IntelliJ: File > Open, and choose the wordle-starter folder.
3. Mark src as the Sources Root and test as the Test Sources Root
   (right-click the folder > Mark Directory as).
4. Add JUnit 5 to the project when IntelliJ offers it.

THE PROJECT DOES NOT COMPILE YET. THAT IS DELIBERATE.

ScorerTest calls methods that do not exist, so the project opens with errors.
Those errors are your to-do list. Making ScorerTest compile means writing
exactly the methods it asks for, with exactly the parameters it passes, in
exactly the order it passes them.

Receiving a project that does not compile is the assignment.
Handing one back is a failure to finish. Those are different things.
If a method defeats you, leave it returning a placeholder with a TODO
comment so the rest of your project still builds and still passes tests.

WHAT IS IN HERE

  src/chapter7/wordle/
      Scorer.java      empty - you write it
      Game.java        empty - you write it
      WordleApp.java   empty - you write it
      WordBank.java    PROVIDED. 437 words. Do not change it and do not
                       test it. It is here so you never have to type a
                       word list.

  test/chapter7/wordle/
      ScorerTest.java  COMPLETE and part of the specification.
                       Do not edit it. Your Scorer must pass all eleven.
      GameTest.java    empty - you write it

  docs/how-scoring-works.txt   the scoring rules, with worked examples

WHAT TO SUBMIT

  The whole project folder, zipped, with your name in the file name.
  Your two-pass diagram, as a photograph or a drawing file.
  Your UML class diagram.

  Your project must compile.
