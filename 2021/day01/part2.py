import sys
from tempfile import NamedTemporaryFile

from part1 import DEFAULT_INPUT, solve

window_size = 3

input_file = sys.argv[1] if len(sys.argv) > 1 else DEFAULT_INPUT

with NamedTemporaryFile("w") as moving_window_file:
    with open(input_file) as reading_file:
        reading_count = 0
        window = [None] * window_size
        for reading in reading_file:
            window.pop(0)
            window.append(int(reading))
            reading_count += 1
            if reading_count >= window_size:
                moving_window_file.write(str(sum(window)) + '\n')

    moving_window_file.flush()
    solve(moving_window_file.name)
