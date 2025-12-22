package dev.lmuzellec.adventofcode.years.year2025.days.day06.parts;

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
        var input = List.of(
                "123 328  51 64 ",
                " 45 64  387 23 ",
                "  6 98  215 314",
                "*   +   *   +"
        );

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(3263827L);
    }
}