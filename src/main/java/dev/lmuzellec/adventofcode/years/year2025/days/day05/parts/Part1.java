package dev.lmuzellec.adventofcode.years.year2025.days.day05.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day05.Day05;
import dev.lmuzellec.adventofcode.years.year2025.days.day05.IngredientRangesAndIds;

@Part(1)
public class Part1 implements Day05<Long> {
    @Override
    public Long solve(IngredientRangesAndIds input) {
        var count = 0L;

        for (var ingredientId : input.ingredientIds()) {
            if (input.ranges()
                    .stream()
                    .anyMatch(ingredientRange -> ingredientRange.inRange(ingredientId))) {
                count++;
            }
        }

        return count;
    }
}
