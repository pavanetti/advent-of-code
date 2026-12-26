import sys


def parse(text):
    return text.splitlines()


def part1(data):
    return None


def part2(data):
    return None


if __name__ == "__main__":
    part, file_name = sys.argv[1:]
    with open(file_name) as file:
        print({"1": part1, "2": part2}[part](parse(file.read())))
