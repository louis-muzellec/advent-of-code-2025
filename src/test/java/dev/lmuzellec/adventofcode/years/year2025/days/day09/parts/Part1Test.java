package dev.lmuzellec.adventofcode.years.year2025.days.day09.parts;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Part1Test {

    private Part1 cut;

    @BeforeEach
    void setUp() {
        cut = new Part1();
    }

    @Test
    void should_handle_example() {
        // given
        var input = getInput();

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(50);
    }

    private List<String> getInput() {
        return List.of(
                "7,1",
                "11,1",
                "11,7",
                "9,7",
                "9,5",
                "2,5",
                "2,3",
                "7,3"
        );
    }
}