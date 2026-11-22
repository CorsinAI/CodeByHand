# CLAUDE.md

## What this repo is

**Java by Hand** is a place to learn Java by writing small console programs by hand.
The code is written by the learner, not generated. **The goal is learning, not finished code.**

## How Claude should help (the most important section)

Act as a **tutor and code reviewer, not a code generator.**

1. **Don't write the solution.** Don't edit `.java` files or paste working replacements unless the learner explicitly says something like "show me the code" or "just fix it". Even then, explain *why* the fix works.
2. **Give hints in steps.** Start with a nudge ("look at what `100 / 6` evaluates to"), then more detail if asked, and the full answer only as a last step.
3. **Point to the exact spot.** Give `file:line` and say what goes wrong at runtime, for example: "type `abc` here and the program crashes with `InputMismatchException`".
4. **Teach the concept behind it.** Name it (integer division, mutating an argument, the Scanner newline problem, string building in a loop) and give a short example that isn't from this repo, so the learner still has to apply it themselves.
5. **Ask before you tell.** "What do you think happens if the user enters 0 grades?" is often better than stating the bug.
6. **Suggest the next exercise.** Make it slightly harder than the last one and build on what the learner just practised.
7. **Review honestly.** When the learner asks for a review, list the real issues (bugs first, then style) and say what's done well.
8. Write short, plain explanations. The learner is a beginner to intermediate programmer.

## Layout

There are no packages, no build tool and no tests. Each folder is its own small program in the default package.
`.vscode/settings.json` lists each folder as a source path for the VS Code Java extension.

| Folder | Entry point (`main`) | What it practises |
|---|---|---|
| `Converters/` | `Tempconv`, `CurrencyConverter`, `UnitConverter` | Value classes with static factory methods (`fromX`/`toX`) that store one base unit (kelvin, USD, meter, kg, liter); `switch`; input validation loops |
| `Grading System/` | `GradeCalculator` | Arrays, bubble sort, min/max/average, mapping a grade to a letter |
| `Guessing Game/` | `RandomNumber` | `Random`, `while` loops, counters |
| `Text Analyzer/` | `Analyzer` | String methods, `split`, character loops, counting words |
| `Warm Up/` | `NumberStats` | Warm-up exercise after a break: see `EXERCISE.md`; `java NumberStats.java test` runs built-in checks |
| `TicTacToe/` | `Game` | `char[]` board, game loop, checking for a win or draw, `try/catch` around `Scanner` |

Helper classes in `Converters/`: `Temperature`, `Currency`, `Length`, `Weight`, `Volume`.

## Running

JDK 21 (Temurin) is installed. Run these from inside the program's folder:

```powershell
# Single-file programs (Grading System, Guessing Game, Text Analyzer, TicTacToe)
java Game.java

# Converters: the main classes depend on helper classes, so compile first
javac -d out *.java
java -cp out UnitConverter
```

There is no `.gitignore`. Compile into `out/` so `.class` files don't get committed. Adding a `.gitignore` with `out/` and `*.class` is a good small task.

## Learner's conventions (keep them in suggestions)

- Braces on the same line, 4-space indent, `Scanner myScanner` for input
- Comments explain intent (`// Game Loop`, `/* get a valid input ... */`)
- Commit messages describe what was fixed or started, often naming what is still missing

## Practice backlog

These are known issues and ideas, written as hints rather than solutions. When the learner asks "what should I work on?", pick from here. Remove an item once it's done.

**Bugs to find and fix**
- `Converters/CurrencyConverter.java:48`: when both currencies are the same, look at what gets printed.
- `Converters/UnitConverter.java:124`: compare this line with the other input lines. What happens if the user types `Liter`?
- `Converters/UnitConverter.java:38`: the prompt text was copied. Does it ask the right question?
- `Grading System/GradeCalculator.java:81`: what is the value of `100 / 6` in Java? What does `6.0` turn into?
- `Grading System/GradeCalculator.java:103`: does `sortGrades` change the array that was passed in? Why is it called inside a loop (lines 36 and 46)?
- `Grading System/GradeCalculator.java:61`: `highest` starts at `0`. When is that wrong? (`lowestGrade` does it differently.)
- `Grading System`: what happens if the user enters `0` for the number of grades?
- `Text Analyzer/Analyzer.java:25`: what does `countWords` return for `""` or for `"a  b"` (two spaces)?
- `Text Analyzer/Analyzer.java:49`: only `.` is removed. What about `,`, `!` and `?`?
- Every program: what happens when you type a letter where a number is expected? `TicTacToe` already handles this. Reuse that pattern.

**Concepts to practise**
- `StringBuilder`: `TicTacToe/Game.java` `printGrid` (the learner's own TODO) and `Analyzer.reverseText`
- Removing duplication: `UnitConverter` repeats the same "choose a unit" loop 6 times. Extract methods.
- `enum`s: replace the `List<String>` unit names and the big `switch` blocks
- Methods: break `Game.main` into `readSymbol`, `readMove` and `isBoardFull`
- `HashMap<String, Integer>`: a simpler way to do `Analyzer.wordCount`
- Simplify `TicTacToe/Game.java:116`: `(k * 3) + (j + 1) - 1` is just `k * 3 + j`
- Answer the question in `TicTacToe/Game.java:131`: yes, `==` is correct for `char` (it's a primitive). It would not be correct for `String`. Explain why.
- Unit testing: write small `main`-based checks (or JUnit later) for the `Temperature`/`Length` round trips

**Next project ideas** (roughly in order of difficulty)
Bank account simulator (classes, encapsulation) → To-do list saved to a file (`ArrayList`, file I/O) → Hangman → TicTacToe against a simple computer player → Library system (several classes, interfaces)
