package dev.lmuzellec.adventofcode.years.year2025.days.day09.parts;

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
    void should_handle_real_data() {
        // given
        var input = List.of(
                "97819,50153",
                "97819,51361",
                "97695,51361",
                "97695,50153"
        );

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(151125);
    }
}