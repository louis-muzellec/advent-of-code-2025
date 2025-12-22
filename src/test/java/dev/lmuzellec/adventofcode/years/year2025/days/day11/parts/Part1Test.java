package dev.lmuzellec.adventofcode.years.year2025.days.day11.parts;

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
        assertThat(result).isEqualTo(5L);
    }

    private List<String> getInput() {
        return List.of(
                "aaa: you hhh",
                "you: bbb ccc",
                "bbb: ddd eee",
                "ccc: ddd eee fff",
                "ddd: ggg",
                "eee: out",
                "fff: out",
                "ggg: out",
                "hhh: ccc fff iii",
                "iii: out"
        );
    }
}