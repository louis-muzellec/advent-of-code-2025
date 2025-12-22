package dev.lmuzellec.adventofcode.years.year2025.days.day07.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day07.Day07;
import dev.lmuzellec.adventofcode.years.year2025.days.day07.Splitter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Part(1)
public class Part1 implements Day07<Long> {
    @Override
    public Long solve(List<String> input) {
        var xStart = input.getFirst().indexOf("S");
        var reachedSplitter = new HashSet<Splitter>();

        beam(input, xStart, 1, reachedSplitter);

        return (long) reachedSplitter.size();
    }

    void beam(List<String> input, int x, int y, Set<Splitter> reachedSplitters) {
        if (y >= input.size() || x < 0 || x >= input.getFirst().length()) {
            return;
        }

        if (input.get(y).charAt(x) == '^') {
            if (!reachedSplitters.contains(new Splitter(x, y))) {
                reachedSplitters.add(new Splitter(x, y));
                beam(input, x - 1, y, reachedSplitters);
                beam(input, x + 1, y, reachedSplitters);
            }
        } else {
            beam(input, x, y + 1, reachedSplitters);
        }
    }
}
