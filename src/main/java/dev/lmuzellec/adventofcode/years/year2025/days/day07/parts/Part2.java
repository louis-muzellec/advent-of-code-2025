package dev.lmuzellec.adventofcode.years.year2025.days.day07.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day07.Day07;
import dev.lmuzellec.adventofcode.years.year2025.days.day07.Splitter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Part(2)
public class Part2 implements Day07<Long> {
    @Override
    public Long solve(List<String> input) {
        var xStart = input.getFirst().indexOf("S");
        Map<Splitter, Long> memo = new HashMap<>();

        return beam(input, xStart, 1, memo);
    }

    Long beam(List<String> input, int x, int y, Map<Splitter, Long> memo) {
        if (memo.containsKey(new Splitter(x, y))) {
            return memo.get(new Splitter(x, y));
        }
        if (x < 0 || x >= input.getFirst().length()) {
            return 0L;
        }
        if (y >= input.size()) {
            memo.put(new Splitter(x, y), 1L);
            return 1L;
        }
        if (input.get(y).charAt(x) == '^') {
            var count = beam(input, x - 1, y, memo) +
                    beam(input, x + 1, y, memo);
            memo.put(new Splitter(x, y), count);
            return count;
        } else {
            var count = beam(input, x, y + 1, memo);
            memo.put(new Splitter(x, y), count);
            return count;
        }
    }
}
