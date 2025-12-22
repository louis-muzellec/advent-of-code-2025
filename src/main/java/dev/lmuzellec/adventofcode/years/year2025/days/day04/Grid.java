package dev.lmuzellec.adventofcode.years.year2025.days.day04;

import java.util.List;
import java.util.stream.Stream;

public record Grid(
        List<List<Boolean>> grid
) {
    private static final Character ROLL_OF_PAPER = '@';

    public Grid(Stream<String> input) {
        this(
                input.map(line -> line.chars()
                        .mapToObj(c -> (char) c)
                        .map(ROLL_OF_PAPER::equals)
                        .toList()
                ).toList()
        );
    }
}
