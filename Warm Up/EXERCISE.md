# Warm-Up: Number Stats

A small exercise to get back into Java. It uses only things you've already done in this repo:
`Scanner`, loops, `if`, arrays and static methods. Plan for about 30–60 minutes.

## The program

The user types numbers one at a time. When they type `done`, the program prints some statistics:

```
Enter a number (or 'done' to finish):
4
Enter a number (or 'done' to finish):
-2
Enter a number (or 'done' to finish):
hello
That's not a number, try again.
Enter a number (or 'done' to finish):
10
Enter a number (or 'done' to finish):
done

Count:   3
Sum:     12
Average: 4.0
Min:     -2
Max:     10
Evens:   3
```

## Steps (do them in order and run the program after each one)

Open `NumberStats.java`. The method signatures are already there. You fill in the bodies.

1. **Warm up your fingers.** Implement `sum`, `min`, `max` and `countEvens`.
   Run `java NumberStats.java test` and the built-in checks tell you which methods are correct.
2. **`average`.** Careful: `12 / 3` and `12 / 5` don't behave the same in Java. Make sure the average of `{1, 2}` is `1.5`.
3. **Input loop in `main`.** Keep asking for input until the user types `done`.
   - Start simple: assume the user always types a valid number.
   - Then handle `hello` without crashing. Hint: look at how you did it in `TicTacToe/Game.java`, or look up `Integer.parseInt`.
4. **Storing the numbers.** You don't know in advance how many numbers the user will type, so an `int[]` is awkward here.
   Which collection have you used before that can grow? (It's in `Converters/`.)
   Convert it to an `int[]` before calling your methods, or change the method signatures. Your choice.
5. **Edge case.** What happens if the user types `done` right away? Make the program print a friendly message instead of crashing or showing `NaN`.

## Bonus (only if you feel like it)

- Print the numbers sorted. Reuse your bubble sort idea from `GradeCalculator`, but **don't** change the original array.
- Print the **median**.
- Build the final report with a `StringBuilder` instead of many `println`s.

## When you're done

Ask Claude to "review my warm-up". You'll get feedback and a hint at the next exercise.
