# Advent of Code

My [Advent of Code](https://adventofcode.com) solutions, used as an excuse to
learn languages, paradigms and tools.

## Workflow

```sh
./aoc new 2022 8 clj    # download the text, create 2022/day08/solution.clj
./aoc test 2022 8 1     # run part 1 on the example, compare with the expected answer
./aoc run 2022 8 1      # run part 1 on my input
./aoc fetch 2022 8 --refresh   # after submitting part 1: get the part 2 text
./aoc status            # which days are solved, in which language
```

## Layout

```
aoc                     the helper script (Python, no dependencies)
lib/clj/aoc/utils.clj   shared Clojure code, required as aoc.utils
templates/solution.*    starting point for each language
2022/day08/             one folder per solved day, any language
puzzles/2022/08/        local only, not committed:
  puzzle.md               original text
  input.txt               my input
  example.txt             example from the text (example2.txt if part 2 has its own)
  example.expected        expected example answers: line 1 = part 1, line 2 = part 2
```

`example.txt` and `example.expected` are guessed from the text the first time.
Check them, and edit them if the guess is wrong; `fetch` will not overwrite edits.
A `?` means the answer is not known yet.

## Solutions

A day folder has either

- `solution.<ext>`, called with `<part> <input file>`, or
- `part1.<ext>` and `part2.<ext>`, called with `<input file>`,

and prints the answer. To add a language, add a line to `RUNNERS` in `aoc` and a
`templates/solution.<ext>`.

## Setup

- **Clojure**: [Babashka](https://babashka.org) (`bb`), which starts instantly and needs no JVM.
- **Haskell**: GHC. 2022 day 1 part 2 also needs the `heap` package:
  `cabal install --lib heap --package-env=.`
- **Inputs and part 2 texts** need a login. Copy the value of the `session` cookie from
  adventofcode.com (browser dev tools) into a file named `.session`. It is git-ignored; treat
  it like a password.

## Why the puzzles are not in the repository

The author asks people [not to redistribute](https://adventofcode.com/about) puzzle texts or
inputs. (Seven inputs committed in 2022 are still tracked.) `./aoc fetch 2021-2026` downloads them again, slowly, and caches every page.

## Commits

One commit per solved part or day: `Add solution for challenge YYYYDD[/part]`.
Refactors and tooling go in their own commits.
