package dev.lmuzellec.adventofcode.years.year2025.days.day02.parts;

import dev.lmuzellec.adventofcode.years.year2025.days.day02.ProductIdRange;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    void should_return_expected_given_productIdsRange(ProductIdRange productIdRange, Long expected) {
        // when
        var result = cut.solve(List.of(productIdRange));

        // then
        assertThat(result).isEqualTo(expected);
    }

    static Stream<Arguments> should_return_expected_given_productIdsRange() {
        return Stream.of(
                Arguments.of(new ProductIdRange("11-22"), 33L),
                Arguments.of(new ProductIdRange("95-115"), 210L),
                Arguments.of(new ProductIdRange("998-1012"), 2009L),
                Arguments.of(new ProductIdRange("1188511880-1188511890"), 1188511885L),
                Arguments.of(new ProductIdRange("222220-222224"), 222222L),
                Arguments.of(new ProductIdRange("1698522-1698528"), 0L),
                Arguments.of(new ProductIdRange("446443-446449"), 446446L),
                Arguments.of(new ProductIdRange("38593856-38593862"), 38593859L),
                Arguments.of(new ProductIdRange("565653-565659"), 565656L),
                Arguments.of(new ProductIdRange("824824821-824824827"), 824824824L),
                Arguments.of(new ProductIdRange("2121212118-2121212124"), 2121212121L)
        );
    }

    @Test
    void should_return_4174379265() {
        // given
        var productIdRanges = List.of(
                new ProductIdRange("11-22"),
                new ProductIdRange("95-115"),
                new ProductIdRange("998-1012"),
                new ProductIdRange("1188511880-1188511890"),
                new ProductIdRange("222220-222224"),
                new ProductIdRange("1698522-1698528"),
                new ProductIdRange("446443-446449"),
                new ProductIdRange("38593856-38593862"),
                new ProductIdRange("565653-565659"),
                new ProductIdRange("824824821-824824827"),
                new ProductIdRange("2121212118-2121212124")
        );

        // when
        var result = cut.solve(productIdRanges);

        // then
        assertThat(result).isEqualTo(4174379265L);
    }
}