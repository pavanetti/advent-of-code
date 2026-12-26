import sys

DEFAULT_INPUT = "../../puzzles/2021/01/input.txt"

def solve(file):
    with open(file) as reading_file:
        count, previous = 0, None
        for current in reading_file:
            if previous and int(current) > int(previous):
                count += 1
            previous = current
        print(count)

if __name__ == "__main__":
    solve(sys.argv[1] if len(sys.argv) > 1 else DEFAULT_INPUT)
