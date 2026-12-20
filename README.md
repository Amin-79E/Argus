# Java Hangman

A terminal Hangman game written in Java. Guess the hidden word one letter at a time before the stick figure is complete.

## Features

- ASCII art that builds up with each wrong guess
- Reveals every matching position for a correct letter
- Win and lose detection (6 wrong guesses allowed)
- Shows the word and its meaning at the end

## How to run

Requires JDK 17 or newer (text blocks and switch expressions).

```
javac Hangman.java
java Hangman
```

## How to play

1. The word is shown as underscores.
2. Type one letter and press Enter.
3. Correct letters are revealed in place. Wrong letters add a body part.
4. Reveal the whole word to win. Six wrong guesses and you lose.

## Roadmap

- [ ] Track guessed letters and don't penalize repeats
- [ ] Validate input (letters only)
- [ ] Random word and meaning from a list
- [ ] Keep the ASCII art the same height at every stage

## What I learned

Loops and conditions, `ArrayList`, `Scanner` input, switch expressions, text blocks.

---

*My function is to build and achieve.*
