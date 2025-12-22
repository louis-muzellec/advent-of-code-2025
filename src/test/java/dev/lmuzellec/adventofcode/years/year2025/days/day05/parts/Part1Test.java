package dev.lmuzellec.adventofcode.years.year2025.days.day05.parts;

import dev.lmuzellec.adventofcode.years.year2025.days.day05.IngredientRange;
import dev.lmuzellec.adventofcode.years.year2025.days.day05.IngredientRangesAndIds;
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
        var ingredientRanges = List.of(
                new IngredientRange(3L, 5L),
                new IngredientRange(10L, 14L),
                new IngredientRange(16L, 20L),
                new IngredientRange(12L, 18L)
        );
        var ingredientIds = List.of(1L, 5L, 8L, 11L, 17L, 32L);
        var ingredientRangeAndIds = new IngredientRangesAndIds(ingredientRanges, ingredientIds);

        // when
        var result = cut.solve(ingredientRangeAndIds);

        // then
        assertThat(result).isEqualTo(3L);
    }
}