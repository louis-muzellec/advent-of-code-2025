package dev.lmuzellec.adventofcode.years.year2025.days.day03.parts;

import dev.lmuzellec.adventofcode.years.year2025.days.day03.Bank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class Part2Test {

    private Part2 cut;

    @BeforeEach
    void setUp() {
        cut = new Part2();
    }

    @ParameterizedTest
    @MethodSource
    void should_return_expectedJoltage_given_bank(Bank bank, Long expectedJoltage) {
        // when
        var result = cut.solve(List.of(bank));

        // then
        assertThat(result).isEqualTo(expectedJoltage);
    }

    private static Stream<Arguments> should_return_expectedJoltage_given_bank() {
        return Stream.of(
                Arguments.of(new Bank("987654321111111"), 987654321111L),
                Arguments.of(new Bank("811111111111119"), 811111111119L),
                Arguments.of(new Bank("234234234234278"), 434234234278L),
                Arguments.of(new Bank("818181911112111"), 888911112111L)
        );
    }

}