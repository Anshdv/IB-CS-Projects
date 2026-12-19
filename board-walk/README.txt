BOARD WALK
Chapter 9 programming assignment - inheritance


THE PROJECT DOES NOT COMPILE WHEN YOU OPEN IT. THAT IS ON PURPOSE.

PlayerTest.java is finished and it calls methods that do not exist yet. Every
error IntelliJ shows you is an item on your to-do list. Making PlayerTest
compile means writing exactly the methods it asks for, with exactly the
parameters it passes - which is the whole lesson in what a contract is.

Receiving a broken project is the assignment.
Handing one back is not. What you submit must compile and must run.


WHAT IS IN HERE

  src/      Eleven empty class files. The names and the layout are fixed; what
            goes inside them is yours. There are no method stubs, no instance
            variables and no comments, because choosing those is the work.

  test/     PlayerTest.java is written for you and is part of the specification.
            Your Player must pass all ten of its tests without you changing any
            of them. The other four test files are empty, with a comment listing
            what has to be covered. How to cover it is your decision.

  docs/     board-layout.txt - the twenty spaces, their prices and their groups.
            Copy it. Transcribing a table is not what is being graded.


SETTING IT UP IN INTELLIJ

  1. File > Open, and choose the board-walk folder.
  2. Right-click src, Mark Directory as > Sources Root.
  3. Right-click test, Mark Directory as > Test Sources Root.
  4. If JUnit 5 is not on the classpath, put the caret on an import in
     PlayerTest, press Alt+Enter, and add JUnit 5 to the classpath.
  5. Run PlayerTest. Everything fails. Start there.


THE ONE RULE THAT CANNOT BE BROKEN

  BoardWalkApp is the only class allowed to print.

  No other class may contain System.out, System.err or a Scanner. A business
  class that prints scores zero for that class, with no partial credit and no
  discussion.

  The reason is not neatness. A class that prints cannot be tested
  automatically - a test can check what a method returns, but it cannot easily
  check what scrolled past on a console. Every method that hands its result back
  instead of printing it is a method your tests can hold to account. That is why
  landedOn returns a sentence rather than printing one.


WHAT TO SUBMIT

  The whole board-walk folder, zipped, with your name in the file name.
  It must compile. It must run. Run BoardWalkApp once before you zip it.

  If one method defeats you, do not leave the project broken. Leave that method
  returning a placeholder with a TODO comment and hand in everything else. A
  project that compiles and passes half its tests is worth far more than a
  project that does not build.
