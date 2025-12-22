package dev.lmuzellec.adventofcode.years.year2025.days.day07.parts;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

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
        var input = getInput();

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(40L);
    }

    private List<String> getInput() {
        return List.of(".......S.......",
                "...............",
                ".......^.......",
                "...............",
                "......^.^......",
                "...............",
                ".....^.^.^.....",
                "...............",
                "....^.^...^....",
                "...............",
                "...^.^...^.^...",
                "...............",
                "..^...^.....^..",
                "...............",
                ".^.^.^.^.^...^.",
                "..............."
        );
    }
}