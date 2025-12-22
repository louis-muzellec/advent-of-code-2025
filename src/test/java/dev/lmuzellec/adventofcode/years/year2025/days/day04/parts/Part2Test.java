package dev.lmuzellec.adventofcode.years.year2025.days.day04.parts;

import dev.lmuzellec.adventofcode.years.year2025.days.day04.Grid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class Part2Test {

    private Part2 cut;

    @BeforeEach
    void setUp() {
        cut = new Part2();
    }

    @Test
    void should_handle_example() {
        // given
        var input = getExample();

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(43);
    }

    private Grid getExample() {
        return new Grid(Stream.of("..@@.@@@@.",
                "@@@.@.@.@@",
                "@@@@@.@.@@",
                "@.@@@@..@.",
                "@@.@@@@.@@",
                ".@@@@@@@.@",
                ".@.@.@.@@@",
                "@.@@@.@@@@",
                ".@@@@@@@@.",
                "@.@.@@@.@."
        ));
    }
}