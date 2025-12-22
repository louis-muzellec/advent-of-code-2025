package dev.lmuzellec.adventofcode.years.year2025.days.day10.parts;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class Part1Test {

    private Part1 cut;

    @BeforeEach
    void setUp() {
        cut = new Part1();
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
        assertThat(result).isEqualTo(7);
    }

    @ParameterizedTest
    @MethodSource
    void should_handle_examples_individually(
            String input, Long expected
    ) {
        // when
        var result = cut.solve(List.of(input));

        // then
        assertThat(result).isEqualTo(expected);
    }

    private static Stream<Arguments> should_handle_examples_individually() {
        return Stream.of(
                Arguments.of("[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}", 2L),
                Arguments.of("[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}", 3L),
                Arguments.of("[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}", 2L),
                Arguments.of("[..#.###...] (3,7) (1,2,3,4,6,7,8) (1,3,5,6,9) (0,1,6,7,8) (0,1,2,4,5,8,9) (2,4,7) (0,9) (0,1,3,4,5,6,7,8,9) (0,1,4,5,7,8,9) (0,1,2,3,4,5,7,9) {63,68,45,43,54,37,49,70,53,53}", 9L),
                Arguments.of("[.###..#.] (0,2,4) (0,2) (0,1,3,4) (1,2,4,5,7) (0,6) (2,4) (0,2,3,5,7) (0,1,2,3,5) (0) {90,32,82,32,49,48,18,38}", 3L)
        );
    }
}