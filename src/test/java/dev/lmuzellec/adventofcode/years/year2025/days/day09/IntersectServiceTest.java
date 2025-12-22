package dev.lmuzellec.adventofcode.years.year2025.days.day09;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class IntersectServiceTest {

    @ParameterizedTest
    @MethodSource
    void should_return_expected_given_example_when_calling_rectangleIntersect(
            Tile tile1, Tile tile2, Tile otherTile1, Tile otherTile2, boolean expected
    ) {
        // when
        var intersect = IntersectService.rectangleIntersect(tile1, tile2, otherTile1, otherTile2);

        // then
        assertThat(intersect).isEqualTo(expected);
    }

    private static Stream<Arguments> should_return_expected_given_example_when_calling_rectangleIntersect() {
        return Stream.of(
                Arguments.of(new Tile("10,10"), new Tile("20,20"), new Tile("5,15"), new Tile("15,15"), true),
                Arguments.of(new Tile("10,10"), new Tile("20,20"), new Tile("12,12"), new Tile("12,18"), true),
                Arguments.of(new Tile("10,10"), new Tile("20,20"), new Tile("10,15"), new Tile("20,15"), true),
                Arguments.of(new Tile("97819,50153"), new Tile("97695,51361"), new Tile("97819,51361"), new Tile("97695,51361"), false),
                Arguments.of(new Tile("97819,50153"), new Tile("97819,51361"), new Tile("2454,51063"), new Tile("1936,51063"), false)
        );
    }

    @ParameterizedTest
    @MethodSource
    void should_return_expected_given_example_when_calling_segmentIntersect(
            Tile tile1, Tile tile2, Tile otherTile1, Tile otherTile2, boolean expected
    ) {
        // when
        var intersect = IntersectService.segmentIntersect(tile1, tile2, otherTile1, otherTile2);

        // then
        assertThat(intersect).isEqualTo(expected);
    }

    private static Stream<Arguments> should_return_expected_given_example_when_calling_segmentIntersect() {
        return Stream.of(
                Arguments.of(new Tile("10,10"), new Tile("10,20"), new Tile("5,15"), new Tile("15,15"), true),
                Arguments.of(new Tile("10,10"), new Tile("10,20"), new Tile("15,15"), new Tile("5,15"), true),
                Arguments.of(new Tile("10,10"), new Tile("10,20"), new Tile("15,15"), new Tile("20,15"), false),
                Arguments.of(new Tile("10,10"), new Tile("20,10"), new Tile("5,15"), new Tile("15,15"), false)
        );
    }
}