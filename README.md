# Unit testing

This lab will introduce you to unit testing. You do not need to write code to solve a problem; instead you will be designing tests to identify bugs in the code that has been provided to you.

## Code to Write

I wrote a source code file called `Main.java` which has seven methods in it.
- Five of these methods have the method signature `public static double average1(int[] nums)`. They each take an `int[]` as input and attempt to compute the average of the values in the array. If the array is empty, the method will return `0`.
- Two of these methods have the method signature `public static boolean isPrime2(int num)`. They take an `int` as input and attempt to determine whether the input value is prime or not.

You might notice something odd - `Main.java` is not actually present! I pre-compiled it into a jar file (`CS2Lab-Mystery.jar`). That means you are attempting to debug methods whose implementation you can't even see! This will help introduce you to test-driven development: you should think about and design tests independently of implementing methods. In many software development companies, writing and testing the code are two separate jobs with two separate tracks.

You only need to write code in `MainTest.java`. There are seven different methods, each of which is meant to test one of the methods in `Main.java`. Your job is to add more tests. Add lots and lots and lots of tests. Your goal is to determine which methods are correct, and which methods are incorrect. Furthermore, you want to determine why the incorrect methods are incorrect. You should explain why it is incorrect using your test cases (not by inspecting the method code).

## Unit Testing

To run your tests, type the following in the console and press enter:
```
gradle test
```
When you run it at the start, all tests will pass. This is because the tests are not very exhaustive. Your job is to add a larger suite of tests to determine which methods are correct, which methods are incorect, and why those methods are incorrect.

## Running Without Unit Testing

There is a
`main` method inside of `Main.java` that has some basic code.
```
bash run.bash
```
This command still uses `gradle`, so you'll see a message about the build succeeding before seeing any output from your
code. Ultimately though, this won't really help you much since you can't touch or even see the code that was originally inside `Main.java`.

## Saving your work

Whenever you want to save your work and save your most up-to-date changes to your GitHub repo, execute the following sequence of three commands by typing them in the terminal and pressing enter after each one.

```
git add *
git commit -m "Updated code"
git push
```

If these three commands do not all succeed, then your code is not in the repository yet. If any of these commands give errors indicating that the code cannot be added, committed, or pushed, then let me know so that I can help.
