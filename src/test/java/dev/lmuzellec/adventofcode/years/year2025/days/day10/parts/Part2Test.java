package dev.lmuzellec.adventofcode.years.year2025.days.day10.parts;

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
    void should_handle_examples() {
        // given
        var input = List.of(
                "[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}",
                "[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}",
                "[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}"
        );

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(33);
    }

}