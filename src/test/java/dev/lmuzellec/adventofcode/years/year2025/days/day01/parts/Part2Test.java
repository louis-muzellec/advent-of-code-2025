package dev.lmuzellec.adventofcode.years.year2025.days.day01.parts;

import dev.lmuzellec.adventofcode.years.year2025.days.day01.Rotation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class Part2Test {

    private Part2 cut;

    @BeforeEach
    void setUp() {
        cut = new Part2();
    }

    @Test
    void should_start_at_zero() {
        // given
        var emptyInput = List.<Rotation>of();

        // when
        var result = cut.solve(emptyInput);

        // then
        assertThat(result).isZero();
    }

    @Test
    void should_result_at_6() {
        // given
        var input = getInput();

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    private static List<Rotation> getInput() {
        return Stream.of(
                "L68",
                "L30",
                "R48",
                "L5",
                "R60",
                "L55",
                "L1",
                "L99",
                "R14",
                "L82"
        ).map(Rotation::new).toList();
    }


    @Test
    void should_handle_big_rotations() {
        // given
        var input = getBigInput();

        // when
        var result = cut.solve(input);

        // then
        assertThat(result).isEqualTo(5);
    }

    private List<Rotation> getBigInput() {
        return Stream.of(
                "L250",
                "L20",
                "R120"
        ).map(Rotation::new).toList();
    }

}